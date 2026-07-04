package com.sms.ssap.controller;

import com.sms.ssap.dto.DefaultResponse;
import com.sms.ssap.dto.VoteRequest;
import com.sms.ssap.service.VoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vote")
@CrossOrigin(origins = "*")
public class VoteController {

    private final VoteService voteService;

    @PostMapping("/submit")
    public DefaultResponse submitVote(@RequestBody VoteRequest req) {
        return voteService.submitVote(req);
    }
}