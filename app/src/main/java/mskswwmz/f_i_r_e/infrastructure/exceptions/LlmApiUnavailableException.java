package mskswwmz.f_i_r_e.infrastructure.exceptions;

public class LlmApiUnavailableException extends InfrastuctureException {
    public LlmApiUnavailableException() {
        super("Python LLM API Unavailable");
    }
}
