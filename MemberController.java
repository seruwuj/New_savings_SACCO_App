package com.Reigns_Technologies.New_sacco_savings_app.controllers;

import com.Reigns_Technologies.New_sacco_savings_app.models.Member;
import com.Reigns_Technologies.New_sacco_savings_app.repositories.MemberRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberRepository memberRepository;

    // ✅ Constructor Injection (Best Practice)
    public MemberController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // ✅ GET all members
    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // ✅ GET one member by ID
    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        return memberRepository.findById(id)
                .map(ResponseEntity::ok) // return 200 OK with Member
                .orElse(ResponseEntity.notFound().build()); // return 404 if not found
    }

    // ✅ POST - Add a new member
    @PostMapping
    public Member createMember(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    // ✅ PUT - Update a member
    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id, @RequestBody Member updatedMember) {
        return memberRepository.findById(id)
                .map(member -> {
                    member.setName(updatedMember.getName());
                    member.setPhone(updatedMember.getPhone());
                    return ResponseEntity.ok(memberRepository.save(member));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ DELETE - Delete one member
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMember(@PathVariable Long id) {
        return memberRepository.findById(id)
                .map(member -> {
                    memberRepository.delete(member);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
    

    // ✅ DELETE - Delete all members
    @DeleteMapping("/all")
    public void deleteAllMembers() {
        memberRepository.deleteAll();
    }
}
