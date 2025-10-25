package com.team.team.controller;

import com.team.team.dto.*;
import com.team.team.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping("/teams")
    public ResponseEntity<CreateTeamResponse> save(
            @RequestBody CreateTeamRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teamService.save(request));
    }

    @GetMapping("/teams")
    public ResponseEntity<List<GetTeamResponse>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(teamService.getAll());
    }

    @GetMapping("/teams/{teamId}")
    public ResponseEntity<GetTeamMemberResponse> getOne(
            @PathVariable Long teamId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(teamService.getOne(teamId));
    }

    @PutMapping("/teams/{teamId}")
    public ResponseEntity<UpdateTeamResponse> update(
            @PathVariable Long teamId,
            @RequestBody UpdateTeamRequest request
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(teamService.update(teamId, request));
    }

    @DeleteMapping("/teams/{teamId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long teamId
    ) {
        teamService.delete(teamId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
