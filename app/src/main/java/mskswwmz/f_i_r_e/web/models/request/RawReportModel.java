package mskswwmz.f_i_r_e.web.models.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record RawReportModel(
        @NotNull LocalDateTime reportTime,
        @NotNull String location,
        @NotNull String description
) { }
