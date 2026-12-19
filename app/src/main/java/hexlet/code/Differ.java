package hexlet.code;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Objects;

public class Differ {

    public static String generate(String filePath1, String filePath2) throws IOException {
        Map<String, Object> data1 = App.readSettings(filePath1);
        Map<String, Object> data2 = App.readSettings(filePath2);

        Set<String> keys = new TreeSet<>();
        keys.addAll(data1.keySet());
        keys.addAll(data2.keySet());

        StringBuilder result = new StringBuilder("{\n");

        for (String key : keys) {
            boolean existsInFirst = data1.containsKey(key);
            boolean existsInSecond = data2.containsKey(key);

            if (existsInFirst && existsInSecond) {
                Object value1 = data1.get(key);
                Object value2 = data2.get(key);

                if (Objects.equals(value1, value2)) {
                    result.append("    ").append(key).append(": ")
                            .append(value1).append("\n");
                } else {
                    result.append("  - ").append(key).append(": ")
                            .append(value1).append("\n");
                    result.append("  + ").append(key).append(": ")
                            .append(value2).append("\n");
                }
            } else if (existsInFirst) {
                result.append("  - ").append(key).append(": ")
                        .append(data1.get(key)).append("\n");
            } else if (existsInSecond) {
                result.append("  + ").append(key).append(": ")
                        .append(data2.get(key)).append("\n");
            }
        }

        return result.append("}").toString();
    }
}