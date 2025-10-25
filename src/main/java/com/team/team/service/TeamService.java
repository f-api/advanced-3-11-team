package com.team.team.service;

import com.team.member.dto.GetMemberResponse;
import com.team.member.entity.Member;
import com.team.team.dto.*;
import com.team.team.entity.Team;
import com.team.team.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

    @Transactional
    public CreateTeamResponse save(CreateTeamRequest request) {
        Team team = new Team(request.getName());
        Team savedTeam = teamRepository.save(team);
        return new CreateTeamResponse(
                savedTeam.getId(),
                savedTeam.getName(),
                new ArrayList<>()
        );
    }

    @Transactional(readOnly = true)
    public List<GetTeamResponse> getAll() {
        List<Team> teams = teamRepository.findAll();
        return teams.stream()
                .map(team -> new GetTeamResponse(
                        team.getId(), team.getName()
                )).toList();
    }

    @Transactional(readOnly = true)
    public GetTeamMemberResponse getOne(Long teamId) {
        Team team = teamRepository.findById(teamId).orElseThrow(
                () -> new IllegalStateException("없는 팀입니다.")
        );
        List<Member> members = team.getMembers();
        List<GetMemberResponse> dtos = members.stream()
                .map(member -> new GetMemberResponse(
                        member.getId(),
                        member.getNickname()
                )).toList();
        return new GetTeamMemberResponse(
                team.getId(),
                team.getName(),
                dtos
        );
    }

    @Transactional
    public UpdateTeamResponse update(Long teamId, UpdateTeamRequest request) {
        Team team = teamRepository.findById(teamId).orElseThrow(
                () -> new IllegalStateException("없는 팀입니다.")
        );
        team.update(request.getName());
        return new UpdateTeamResponse(team.getId());
    }

    @Transactional
    public void delete(Long teamId) {
        boolean existence = teamRepository.existsById(teamId);
        if (!existence) {
            throw new IllegalStateException("없는 팀입니다.");
        }
        // 지금 member와 연관관계가 맺어져있기 때문에, member 테이블의 column에 team_id가 존재하고 있죠.
        // 만약 어떤 하나의 member라도 지금 지우고자하는 team_id를 FK로 갖고 있는 member가 있다면, 삭제가 안됩니다.
        // 해당 지우고자 하는 team_id를 FK로 갖고 있는 member들을 모두 삭제해야 team도 삭제를 할 수가 있습니다.
        teamRepository.deleteById(teamId);

        // "나는 FK도 걸면서 삭제도 하고 싶다. 그런데 관련 테이블의 데이터가 존재한다고 하더라도 삭제를 하고 싶다!"
        // -> Soft Delete에 대해서 검색해서 공부를 해보시기 바랍니다.
    }
}
