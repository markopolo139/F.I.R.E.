package mskswwmz.f_i_r_e.infrastructure.exceptions;

public class IncorrectLlmApiResponseException extends InfrastuctureException {
    public IncorrectLlmApiResponseException() {
        super("Incorrect LLM API response");
    }
}
