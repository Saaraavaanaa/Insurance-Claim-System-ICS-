package org.ics.policy.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "policy_members")
public class PolicyMember
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long memberId;
    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policies policy;
    private String memberName;
    private String relationship;
    private int age;
    private String gender;

    public PolicyMember() {
    }

    public PolicyMember(Policies policy, String memberName, String relationship, int age, String gender) {
        this.policy = policy;
        this.memberName = memberName;
        this.relationship = relationship;
        this.age = age;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public Policies getPolicy() {
        return policy;
    }

    public void setPolicy(Policies policy) {
        this.policy = policy;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getRelationship() {
        return relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }



}
