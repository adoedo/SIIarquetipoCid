package arsii.negocio.proyecto.ms.config;

import feign.RetryableException;
import feign.Retryer;
import java.util.concurrent.TimeUnit;

public class CustomRetryer implements Retryer {

    private final int maxAttempts;
    private final long backoff;
    private int attempt;

    public CustomRetryer() {
        this(1000, 2000, 3);
    }

    public CustomRetryer(long period, long maxPeriod, int maxAttempts) {
        this.maxAttempts = maxAttempts;
        this.backoff = period;
        this.attempt = 1;
    }

    @Override
    public void continueOrPropagate(RetryableException e) {
        if (e.getCause() instanceof java.net.SocketTimeoutException) {
            throw e;
        }
        if (attempt++ >= maxAttempts) {
            throw e;
        }
        try {
            TimeUnit.MILLISECONDS.sleep(backoff);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public Retryer clone() {
        return new CustomRetryer(backoff, backoff, maxAttempts);
    }
}
