
package hexlet.code;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@Command(
        name = "gendiff",
        mixinStandardHelpOptions = true,
        description = "Compares two configuration files and shows a difference."
)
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
            showDefaultValue = CommandLine.Help.Visibility.ALWAYS
    )
    private String format;

    public static Map<String, Object> readSettings(String filePath) throws IOException {
        var content = Files.readString(Path.of(filePath));
        return new ObjectMapper().readValue(content, new TypeReference<>() {});
    }

    @Override
    public Integer call() throws IOException {
        Map<String, Object> data1 = readSettings(filepath1);
        Map<String, Object> data2 = readSettings(filepath2);

        return 0;
    }

    public static void main(String[] args) {
        new CommandLine(new App()).execute(args);
    }
}
