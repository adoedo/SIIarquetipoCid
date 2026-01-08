package arsii.negocio.proyecto.ms.config;

import feign.Logger;
import feign.Request;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Map;

public class CustomFeignLogger extends Logger {
    private final org.slf4j.Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    protected void log(String configKey, String format, Object... args) {
        logger.info(String.format(methodTag(configKey) + format, args));
    }

    @Override
    protected void logRequest(String configKey, Level logLevel, Request request) {
        StringBuilder curlCommand = new StringBuilder("curl -X ")
                .append(request.httpMethod().name())
                .append(" '")
                .append(request.url())
                .append("'");

        for (Map.Entry<String, Collection<String>> header : request.headers().entrySet()) {
            for (String value : header.getValue()) {
                curlCommand.append(" -H '").append(header.getKey()).append(": ").append(value).append("'");
            }
        }

        if (request.body() != null) {
            String body = new String(request.body(), StandardCharsets.UTF_8);
            curlCommand.append(" -d '").append(body).append("'");
        }

        logger.info("Feign request as curl: {}", curlCommand.toString());
    }
}