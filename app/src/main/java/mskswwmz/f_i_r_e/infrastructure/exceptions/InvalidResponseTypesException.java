package mskswwmz.f_i_r_e.infrastructure.exceptions;

public class InvalidResponseTypesException extends InfrastuctureException {
    public InvalidResponseTypesException() {
        super("Incorrect LLM API response, can't cast to enums available in system");
    }
}
