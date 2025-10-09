package com.example.spring_servlet.domain.member;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
* 동시성 문제가 고려되어 있지 않음, 실무에서는 ConcurrentHashMap, AtomicLong 사용 고려
 * */
public class MemberRepository {

    private static HashMap<Long, Member> store = new HashMap<>();
    private static Long sequence = 0L;

    // spring 없는 싱글톤 패턴
    // final로 instance 인스턴스 한번만 생성
    private static final MemberRepository instance = new MemberRepository();

    // private으로 생성자 막기
    private MemberRepository() {
    }

    // 인스턴스 조회만 열어두기 Getter
    public static MemberRepository getInstance() {
        return instance;
    }

    // 회원 저장
    public Member save(Member member) {
        member.setId(++sequence);
        store.put(member.getId(), member);
        return member;
    }

    public Member findById(Long id) {
        return store.get(id);
    }

    public List<Member> findAll() {
        return new ArrayList<>(store.values());
    }

    public void clearStore() {
        store.clear();
    }

}
