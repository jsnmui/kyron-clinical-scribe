package com.kyron.dto;

import lombok.Data;

@Data
public class DraftRequest {

    private String transcript;

    private String subjective;

    private String objective;

    private String assessment;

    private String plan;

}