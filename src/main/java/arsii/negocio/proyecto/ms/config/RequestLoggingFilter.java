package arsii.negocio.proyecto.ms.config;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class RequestLoggingFilter implements Filter {

    private static final Pattern RUT_DV_PATTERN = Pattern.compile(".*/(\\d+)-(\\w+)/.*");

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        try {
            HttpServletRequest httpRequest = (HttpServletRequest) request;
            String traceId = UUID.randomUUID().toString();
            MDC.put("traceId", traceId);
            MDC.put("uri", httpRequest.getRequestURI());
            Matcher matcher = RUT_DV_PATTERN.matcher(httpRequest.getRequestURI());
            if (matcher.matches()) {
                String rut = matcher.group(1);
                String dv = matcher.group(2);
                MDC.put("rutAutenticado", rut);
                MDC.put("dvAutenticado", dv);
            }

            chain.doFilter(request, response);
        } finally {
            MDC.clear();
        }
    }

    @Override
    public void destroy() {
    }
}