package app.morphe.manager.domain.repository

import app.morphe.manager.data.room.bundles.PatchBundleEntity
import app.morphe.manager.data.room.bundles.Source
import app.morphe.manager.util.SourceUrl
import app.morphe.manager.util.isNewerVersion
import io.ktor.http.Url
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NivqoLegacySourceMigrationTest {
    private fun entity(uid: Int, source: Source, name: String = "Morphe Patches") =
        PatchBundleEntity(
            uid = uid,
            name = name,
            source = source,
            sortOrder = 0,
        )

    @Test fun originalMorpheSourceIsRetired() {
        assertTrue(PatchBundleRepository.isRetiredMorpheEntity(entity(0, Source.API)))
        // A restored backup can give the stock Source.API a different UID.
        assertTrue(PatchBundleRepository.isRetiredMorpheEntity(entity(42, Source.API)))
    }

    @Test fun renamedOriginalDefaultSourceIsAlsoRetired() {
        assertTrue(PatchBundleRepository.isRetiredMorpheEntity(
            entity(0, Source.Remote(Url("https://github.com/SkillGodAk/Nivqo")), "Custom name")
        ))
    }

    @Test fun manuallyAddedMorpheSurvivesReloadAfterItsManifestNameIsRead() {
        val endpoint = SourceUrl.normalizeBundleUrl("https://github.com/MorpheApp/morphe-patches")
        val source = Source.from(endpoint)
        assertTrue(source is Source.Remote)
        assertFalse(PatchBundleRepository.isRetiredMorpheEntity(entity(15, source, "")))
        assertFalse(PatchBundleRepository.isRetiredMorpheEntity(entity(15, source)))
        assertFalse(PatchBundleRepository.isNivqoUpdateNotificationSource(15, endpoint))
    }

    @Test fun customSourcesAndNivqoOfficialSourcesRemain() {
        assertFalse(PatchBundleRepository.isRetiredMorpheEntity(
            entity(16, Source.Remote(Url("https://github.com/other-user/other-patches")), "My patches")
        ))
        assertFalse(PatchBundleRepository.isRetiredMorpheEntity(
            entity(PatchBundleRepository.HUSHFACEBOOK_SOURCE_UID,
                Source.Remote(Url(PatchBundleRepository.HUSHFACEBOOK_UPDATE_ENDPOINT)), "HushFacebook")
        ))
        assertFalse(PatchBundleRepository.isRetiredMorpheEntity(
            entity(PatchBundleRepository.HUSHMESSENGER_SOURCE_UID,
                Source.Remote(Url(PatchBundleRepository.HUSHMESSENGER_UPDATE_ENDPOINT)), "HushMessenger")
        ))
        // Name alone does not authorize erasing a user-added unrelated remote source.
        assertFalse(PatchBundleRepository.isRetiredMorpheEntity(
            entity(17, Source.Remote(Url("https://example.com/patched.json")))
        ))
    }

    @Test fun requiredPatcherVersionOrderingIsCorrect() {
        assertFalse(isNewerVersion("2.7.0", "2.1.0")) // Older requirement is not newer
        assertFalse(isNewerVersion("2.7.0", "2.2.0")) // Older requirement is not newer
        assertTrue(isNewerVersion("2.7.0", "2.8.0")) // Newer requirement must be flagged
    }
}