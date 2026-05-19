package roomescape.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import roomescape.common.interceptor.LoginCheckInterceptor;
import roomescape.common.resolver.LoginMemberArgumentResolver;
import roomescape.dao.MemberDao;
import roomescape.dao.MemberJdbcDao;

import java.util.List;

@Configuration
public class AuthenticationPrincipalConfig implements WebMvcConfigurer {

    private final MemberDao memberDao;

    public AuthenticationPrincipalConfig(MemberDao memberDao) {
        this.memberDao = memberDao;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginCheckInterceptor())
                .addPathPatterns("/reservations/**")
                .excludePathPatterns(
                        "/auth/signup",
                        "/auth/login",
                        "/themes/populars",
                        "/themes",
                        "/themes/times",
                        "/themes/{id}"
                );
    }

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(new LoginMemberArgumentResolver(memberDao));
    }
}
