package com.example.spring_servlet.domain.member;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

class MemberRepositoryTest {

    // 싱글톤 패턴으로 개발했기 때문에 new 사용 불가, MemberRepo에서 getInstance로 인스턴스 호출
    MemberRepository memberRepository = MemberRepository.getInstance();

    @AfterEach
    void afterEach() {
        memberRepository.clearStore();
    }

    @Test
    @DisplayName("저장한 회원과 조회한 회원이 같습니다.")
    void sameCheck() {

        Member eric = new Member("Eric", 28);

        Member saveMember = memberRepository.save(eric);

        Long findId = saveMember.getId();
        Assertions.assertThat(eric.getId()).isEqualTo(findId);
    }

    @Test
    @DisplayName("모든 회원 조회가 가능합니다.")
    void allCheck() {

        Member eric = new Member("eric", 28);
        Member sam = new Member("sam", 44);

        memberRepository.save(eric);
        memberRepository.save(sam);

        List<Member> all = memberRepository.findAll();
        Assertions.assertThat(all.size()).isSameAs(2);
    }
}