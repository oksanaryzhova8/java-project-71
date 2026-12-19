package hexlet.code;

import java.io.IOException;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

@Command(
    name = "gendiff",
    mixinStandardHelpOptions = true,
    description = "Compares two configuration files and shows a difference.")
public class App implements java.util.concurrent.Callable<Integer> {

  @Parameters(index = "0", paramLabel = "filepath1", description = "path to first file")
  private String filepath1;

  @Parameters(index = "1", paramLabel = "filepath2", description = "path to second file")
  private String filepath2;

  @Option(
      names = {"-f", "--format"},
      paramLabel = "format",
      description = "output format",
      defaultValue = "stylish",
      showDefaultValue = CommandLine.Help.Visibility.ALWAYS)
  private String format;

  @Override
  public Integer call() throws IOException {
    System.out.println(Differ.generate(filepath1, filepath2, format));
    return 0;
  }

  public static void main(String[] args) {
    new CommandLine(new App()).execute(args);
  }
}
