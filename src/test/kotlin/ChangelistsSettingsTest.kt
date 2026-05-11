import com.intellij.driver.sdk.ui.components.UiComponent.Companion.waitFound
import com.intellij.driver.sdk.ui.components.common.ideFrame
import com.intellij.driver.sdk.ui.components.elements.checkBox
import com.intellij.driver.sdk.ui.components.elements.waitSelected
import com.intellij.driver.sdk.ui.components.settings.settingsDialog
import com.intellij.driver.sdk.waitFor
import com.intellij.driver.sdk.waitForIndicators
import com.intellij.ide.starter.driver.engine.runIdeWithDriver
import com.intellij.ide.starter.models.IdeInfo
import com.intellij.ide.starter.models.TestCase
import com.intellij.ide.starter.project.GitHubProject
import com.intellij.ide.starter.runner.Starter
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

class ChangelistsSettingsTest {
    @Test
    fun enablesCreateChangelistsAutomaticallySetting() {
        Starter.newContext(
            testName = "enablesCreateChangelistsAutomaticallySetting",
            testCase = TestCase(
                ideaCommunity,
                GitHubProject.fromGithub(
                    branchName = "master",
                    repoRelativeUrl = "jitpack/gradle-simple",
                    commitHash = "abbeb794eb3ae7d9926f5bd7de58477abcbaa906",
                ),
            ).useRelease("2025.2.6.2"),
        ).runIdeWithDriver().useDriverAndCloseIde {
            waitForIndicators(5.minutes)

            ideFrame {
                if (isMinimized()) {
                    unminimize()
                }
                toFront()
                openSettingsDialog()

                settingsDialog {
                    val settingsContent = content()
                    val createChangelistsAutomatically = settingsContent.checkBox {
                        and(
                            byType("javax.swing.JCheckBox"),
                            or(
                                byVisibleText("Create changelists automatically"),
                                byAccessibleName("Create changelists automatically"),
                                byText("Create changelists automatically"),
                            ),
                        )
                    }

                    waitFor("Changelists settings page is opened", timeout = 30.seconds) {
                        runCatching {
                            openTreeSettingsSection(
                                "Version Control",
                                "Changelists",
                                fullMatch = false,
                            )
                            createChangelistsAutomatically.waitFound(2.seconds)
                            true
                        }.getOrDefault(false)
                    }

                    createChangelistsAutomatically.waitFound()
                    createChangelistsAutomatically.check()
                    createChangelistsAutomatically.waitSelected(true)

                    assertTrue(
                        createChangelistsAutomatically.isSelected(),
                        "'Create changelists automatically' checkbox should be selected",
                    )

                    okButton.click()
                }
            }
        }
    }

    private companion object {
        val ideaCommunity = IdeInfo(
            productCode = "IC",
            platformPrefix = "Idea",
            executableFileName = "idea",
            fullName = "IntelliJ IDEA Community",
        )
    }
}
