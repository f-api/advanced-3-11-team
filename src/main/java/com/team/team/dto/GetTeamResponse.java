package com.team.team.dto;

import lombok.Getter;

@Getter
public class GetTeamResponse {

    private final Long id;
    private final String name;

    public GetTeamResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
