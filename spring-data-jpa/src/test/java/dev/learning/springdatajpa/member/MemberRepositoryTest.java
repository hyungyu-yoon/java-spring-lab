package dev.learning.springdatajpa.member;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class MemberRepositoryTest {

    @Autowired
    private MemberRepository memberRepository;

    @Test
    void savesMember() {
        Member saved = memberRepository.save(new Member("spring"));

        assertThat(saved.id()).isNotNull();
        assertThat(saved.name()).isEqualTo("spring");
    }
}
