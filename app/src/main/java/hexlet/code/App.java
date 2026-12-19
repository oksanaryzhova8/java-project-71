package hexlet.code;

import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(
        name = "gendiff",
        mixinStandardHelpOptions = true,
        description = "Compares two configuration files and shows a difference."
)
public class App implements Runnable {

    @Override
    public void run() {
    }

    public static void main(String[] args) {
        new CommandLine(new App()).execute(args);
    }
}
