package com.team.member.service;

import com.team.member.dto.CreateMemberRequest;
import com.team.member.dto.CreateMemberResponse;
import com.team.member.dto.GetMemberResponse;
import com.team.member.dto.UpdateMemberTeamRequest;
import com.team.member.entity.Member;
import com.team.member.repository.MemberRepository;
import com.team.team.entity.Team;
import com.team.team.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final TeamRepository teamRepository;

    @Transactional
    public CreateMemberResponse save(CreateMemberRequest request) {
        Member member = new Member(request.getNickname());
        Member savedMember = memberRepository.save(member);
        return new CreateMemberResponse(
                savedMember.getId(),
                savedMember.getNickname()
        );
    }

    @Transactional(readOnly = true)
    public List<GetMemberResponse> getAll() {
        List<Member> members = memberRepository.findAll();
        List<GetMemberResponse> dtos = new ArrayList<>();
        for (Member member : members) {
            GetMemberResponse dto = new GetMemberResponse(
                    member.getId(),
                    member.getNickname()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public GetMemberResponse getOne(Long memberId) {
        Member member = memberRepository.findById(memberId).orElseThrow(
                () -> new IllegalStateException("없는 멤버입니다.")
        );
        return new GetMemberResponse(
                member.getId(),
                member.getNickname()
        );
    }

    @Transactional
    public void updateTeam(Long memberId, UpdateMemberTeamRequest request) {
        Member member = memberRepository.findById(memberId).orElseThrow(
                () -> new IllegalStateException("없는 멤버입니다.")
        );
        Team team = teamRepository.findById(request.getTeamId()).orElseThrow(
                () -> new IllegalStateException("없는 팀입니다.")
        );
        member.updateTeam(team);
    }
}
