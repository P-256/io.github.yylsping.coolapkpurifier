package io.github.yylsping.coolapkpurifier;

import static org.junit.Assert.*;

import java.util.Collections;

import org.junit.Test;

/** Reply-ad regression for the exact 16.7.5 business DEX contract. */
public final class TargetManifest1675ProfileTest {
    private static final long VERSION_CODE = 2612081L;

    private static TargetProfile profile() {
        TargetProfile profile = TestManifests.manifest().validatedProfileFor(VERSION_CODE);
        assertNotNull(profile);
        return profile;
    }

    @Test
    public void replySponsorInstallsOnlyForTheExactHostVersion() {
        TargetManifest manifest = TestManifests.manifest();
        assertEquals("16.7.5", profile().versionName);
        for (long version : new long[]{VERSION_CODE - 1, VERSION_CODE, VERSION_CODE + 1}) {
            TargetProfile selected = manifest.validatedProfileFor(version);
            HookTopology topology = new HookTopology(
                    Collections.singletonMap(PurifierConfig.Feature.REPLY_SPONSOR, true),
                    selected != null);
            assertEquals(version == VERSION_CODE,
                    topology.shouldInstallManifestFeature(PurifierConfig.Feature.REPLY_SPONSOR));
            if (version != VERSION_CODE) {
                assertEquals(InstallResult.UNSUPPORTED_VERSION,
                        topology.installResult(PurifierConfig.Feature.REPLY_SPONSOR));
            }
        }
    }

    @Test
    public void replySponsorUsesTheVerifiedHolderLayoutAndTemplate() {
        ReplySponsorTargetSpec spec = profile().replySponsor;
        assertEquals("Lgi5;->\u0785(Ljava/lang/Object;)V", spec.descriptor());
        assertEquals("\u0788", spec.layoutField);
        assertEquals("com.coolapk.market.model.Entity", spec.entityClass);
        assertEquals("getEntityTemplate", spec.entityTemplateGetter);
        assertEquals("feedDetailReplySponsorCard", spec.entityTemplate);
        assertEquals("com.coolapk.market.view.ad.EntityAdHelper", spec.adHelperClass);
        assertEquals("androidx.databinding.DataBindingComponent", spec.bindingComponentClass);
        assertEquals("androidx.recyclerview.widget.RecyclerView$ViewHolder", spec.viewHolderClass);
    }

    @Test
    public void mandatoryCoreTargetsUseThe1675Contracts() {
        TargetProfile profile = profile();
        assertEquals("com.coolapk.market.view.ad.\u05ef", profile.detailSponsorUi.ownerClass);
        assertEquals("getDetailSponsorCard", profile.detailSponsor.methodName);
        assertEquals("ln7", profile.sameTopic.eventClass);
        assertEquals("\u0e88", profile.sameTopic.semanticMethod);
        assertEquals("gw4", profile.topicDeviceRecommend.ownerClass);
        assertEquals("gw4", profile.topicDeviceRecommend.parameterTypes.get(1));
        assertEquals("\u078d", profile.topicDeviceRecommend.methodName);
        assertEquals("qc5", profile.topicDeviceRecommendUi.ownerClass);
        assertEquals("\u052d", profile.topicDeviceRecommendUi.methodName);
        assertNotNull(profile.autoComment);
        assertNotNull(profile.autoCommentPrompt);
        assertEquals("getRelatedData", profile.relatedData.methodName);
    }
}
