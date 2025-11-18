package mskswwmz.f_i_r_e.web.exception;

import org.springframework.http.HttpStatus;

import java.util.List;

record ApiError(String suggestedAction, String errorMessage, List<ApiSubError> subErrors, HttpStatus httpStatus) { }