package xendroid.compose.settings

import org.junit.Assert.assertEquals
import org.junit.Test
import xendroid.compose.ui.settings.DESCRIPTIONS
import xendroid.compose.ui.settings.TITLES
import xendroid.compose.ui.settings.listOptionStringRes

/** What a player can reach without the "all settings" level is shown translated. */
class SettingTextsCoverageTest {
    private val shown = SettingCatalog.settings(SettingLevel.ADVANCED).map { it.key }

    @Test fun every_essential_and_advanced_setting_has_a_translated_title_and_description() {
        assertEquals("without title", emptyList<String>(), shown.filterNot { it in TITLES })
        assertEquals("without description", emptyList<String>(), shown.filterNot { it in DESCRIPTIONS })
    }

    @Test fun word_options_are_translated_and_names_stay() {
        val words = mapOf(
            "Vulkan|zerofg_mode" to listOf("off", "reallyzero"),
            "Vulkan|zerofg_gpu_priority" to listOf("0", "1", "2"),
            "HID|jit_frame_start" to listOf("0", "1", "2"),
            "Content|license_mask" to listOf("0", "1", "-1"),
            "Network|systemlink_mode" to listOf("auto", "p2p", "relay"),
            "Live|network_mode" to listOf("0"),
        )
        words.forEach { (key, values) ->
            val options = (SettingsSchema.byKey.getValue(key) as Setting.ListChoice).options.map { it.value }
            values.forEach { value ->
                assertEquals("$key has no option $value", true, value in options)
                assertEquals("$key=$value", true, listOptionStringRes(key, value) != null)
            }
        }
        listOf("Network|systemlink_mode" to "lan", "Live|network_mode" to "1", "Live|network_mode" to "2")
            .forEach { (key, value) -> assertEquals("$key=$value", null, listOptionStringRes(key, value)) }
    }
}
