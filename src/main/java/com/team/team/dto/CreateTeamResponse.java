package com.team.team.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class CreateTeamResponse {

    private final Long teamId;
    private final String teamName;
    private final List<Long> memberIds;

    public CreateTeamResponse(Long teamId, String teamName, List<Long> memberIds) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.memberIds = memberIds;
    }
}
