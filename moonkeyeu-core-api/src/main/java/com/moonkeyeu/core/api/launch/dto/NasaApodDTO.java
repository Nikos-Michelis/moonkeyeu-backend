package com.moonkeyeu.core.api.launch.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class NasaApodDTO implements DTOEntity {
    private String title;
    private LocalDate date;
    private String explanation;
    private String copyright;
    private String credit;
    private String alt;
    private String hdurl;
    private String url;
    @JsonProperty("media_type")
    private String mediaType;
}
