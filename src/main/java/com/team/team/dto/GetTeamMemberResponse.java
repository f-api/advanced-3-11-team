package com.team.team.dto;

import com.team.member.dto.GetMemberResponse;
import lombok.Getter;

import java.util.List;

@Getter
public class GetTeamMemberResponse {

    private final Long teamId;
    private final String teamName;
    private final List<GetMemberResponse> members;

    public GetTeamMemberResponse(Long teamId, String teamName, List<GetMemberResponse> members) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.members = members;
    }
}
