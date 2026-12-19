package hexlet.code.formatters;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;

public class Json {

  public static String format(List<Map<String, Object>> diff) {
    ObjectMapper mapper = new ObjectMapper();

    try {
      return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(diff);
    } catch (JsonProcessingException e) {
      throw new IllegalStateException("Failed to serialize diff to JSON", e);
    }
  }
}
