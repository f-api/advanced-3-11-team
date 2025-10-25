package com.team.member.controller;

import com.team.member.dto.CreateMemberRequest;
import com.team.member.dto.CreateMemberResponse;
import com.team.member.dto.GetMemberResponse;
import com.team.member.dto.UpdateMemberTeamRequest;
import com.team.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/members")
    public ResponseEntity<CreateMemberResponse> save(
            @RequestBody CreateMemberRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.save(request));
    }

    @GetMapping("/members")
    public ResponseEntity<List<GetMemberResponse>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(memberService.getAll());
    }

    @GetMapping("/members/{memberId}")
    public ResponseEntity<GetMemberResponse> getOne(
            @PathVariable Long memberId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(memberService.getOne(memberId));
    }

    @PatchMapping("/members/{memberId}/team")
    public ResponseEntity<Void> updateTeam(
            @PathVariable Long memberId,
            @RequestBody UpdateMemberTeamRequest request
    ) {
        memberService.updateTeam(memberId, request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
