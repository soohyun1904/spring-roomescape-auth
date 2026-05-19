package roomescape.domain;

import roomescape.domain.vo.Name;
import roomescape.domain.vo.Password;

public class Member {
    private Long id;
    private Name name;
    private Password password;

    private Member(Long id, Name name, Password password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }

    public static Member create(String name, String password) {
        return new Member(null, new Name(name), new Password(password));
    }

    public static Member restore(Long id, String name, String password) {
        return new Member(id, new Name(name), new Password(password));
    }

    public Long getId() {
        return id;
    }

    public Name getName() {
        return name;
    }

    public Password getPassword() {
        return password;
    }
}
