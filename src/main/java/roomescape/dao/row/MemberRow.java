package roomescape.dao.row;

import roomescape.domain.Member;

public record MemberRow(
        Long id,
        String name,
        String password
)  implements DomainConvertible<Member> {

    public MemberRow(String name, String password) {
        this(null, name, password);
    }

    public static MemberRow from(Member member) {
        return new MemberRow(
                member.getId(),
                member.getName().value(),
                member.getPassword().value()
        );
    }

    @Override
    public Member toDomain() {
        return Member.restore(id, name, password);
    }
}
