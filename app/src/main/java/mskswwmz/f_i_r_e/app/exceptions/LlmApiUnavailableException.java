package mskswwmz.f_i_r_e.app.exceptions;

public class LlmApiUnavailableException extends AppException{
    public LlmApiUnavailableException() {
        super("Python LLM API Unavailable");
    }
}
