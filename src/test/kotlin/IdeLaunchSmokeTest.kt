import com.intellij.driver.sdk.waitForIndicators
import com.intellij.ide.starter.driver.engine.runIdeWithDriver
import com.intellij.ide.starter.models.IdeInfo
import com.intellij.ide.starter.models.TestCase
import com.intellij.ide.starter.project.GitHubProject
import com.intellij.ide.starter.runner.Starter
import org.junit.jupiter.api.Test
import kotlin.time.Duration.Companion.minutes

class IdeLaunchSmokeTest {
    @Test
    fun opensIdeaCommunityWithSampleProject() {
        Starter.newContext(
            testName = "opensIdeaCommunityWithSampleProject",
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
