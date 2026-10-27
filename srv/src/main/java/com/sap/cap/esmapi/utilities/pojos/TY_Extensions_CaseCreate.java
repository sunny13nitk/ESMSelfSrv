package com.sap.cap.esmapi.utilities.pojos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TY_Extensions_CaseCreate
{
    @JsonProperty("LSO_Country")
    private String LSO_Country;
    @JsonProperty("LSO_Language")
    private String LSO_Language;
    @JsonProperty("SIXRequestorType")
    private String SIXRequestorType;
}
