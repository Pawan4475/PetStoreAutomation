package api.utilities;

import java.io.IOException;

public class AllureAutomator {

    public static void runAllureCommand(String resultsPath) {

        try {

            String command = "cmd /c allure serve " + resultsPath;

            ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", command);
            builder.inheritIO();
            Process process = builder.start();
            process.waitFor();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}