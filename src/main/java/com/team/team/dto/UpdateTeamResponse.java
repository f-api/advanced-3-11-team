package com.team.team.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class UpdateTeamResponse {

    private final Long id;

    public UpdateTeamResponse(Long id) {
        this.id = id;
    }
}
