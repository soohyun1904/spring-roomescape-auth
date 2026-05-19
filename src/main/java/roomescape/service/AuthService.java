package roomescape.service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Service;
import roomescape.common.MemberErrorCode;
import roomescape.common.exception.RestApiException;
import roomescape.dao.MemberDao;
import roomescape.dao.row.MemberRow;
import roomescape.domain.Member;

@Service
public class AuthService {
    private final MemberDao memberDao;

    public AuthService(MemberDao memberDao) {
        this.memberDao = memberDao;
    }

    public void register(String name, String password) {
        if (memberDao.existsByName(name)) {
            throw new RestApiException(MemberErrorCode.DUPLICATE_NAME);
        }
        Member member = Member.create(name, password);
        MemberRow row = MemberRow.from(member);
        memberDao.create(row);
    }

    public Member login(String name, String password) {
        return memberDao.findByName(name)
                .filter(row -> row.password().equals(password))
                .map(MemberRow::toDomain)
                .orElseThrow(() -> new RestApiException(MemberErrorCode.INVALID_CREDENTIALS));
    }
}
