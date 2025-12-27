package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {

    @Autowired
    private MemberRepo repo;

    public Member saveMember(Member member) {
        return repo.save(member);
    }

    public List<Member> getAllMembers() {
        return repo.findAll();
    }

    public Member getMemberById(Long id) {
        Optional <Member> temp = repo.findById(id);
        if(temp.isPresent()){
            Member m = temp.get();
            return m;
        }
        return null;
    }

    public Member updateMember(Long id, Member member) {
        if (repo.existsById(id)) {
            member.setMemberId(id);
            return repo.save(member);
        }
        return null;
    }

    public List<Member> getMembersByPhone(String phone) {
        return repo.findByPhone(phone); // Assumes Repo returns List<Member>
    }

    public List<Member> getMembersByEmail(String email) {
        return repo.findByEmail(email);
    }
}