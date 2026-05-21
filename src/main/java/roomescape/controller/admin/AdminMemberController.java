package roomescape.controller.admin;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import roomescape.dto.request.MemberRoleUpdateDto;
import roomescape.service.AuthService;

@RestController
@RequestMapping("/admin/members")
public class AdminMemberController {

    private final AuthService authService;

    public AdminMemberController(AuthService authService) {
        this.authService = authService;
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<Void> updateRole(@PathVariable Long id,
                                           @Valid @RequestBody MemberRoleUpdateDto request) {
        authService.updateRole(id, request);
        return ResponseEntity.noContent().build();
    }
}
