package api.cms.config;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithName;
import io.vertx.core.http.HttpServerRequest;
import org.eclipse.microprofile.config.ConfigProvider;

@ConfigMapping(prefix = "cms", namingStrategy = ConfigMapping.NamingStrategy.VERBATIM)
public interface CmsApplicationProperties {

    @WithName("url")
    String CMSUrl();

    @WithName("user")
    String CMSUser();

    @WithName("password")
    String CMSPassword();

    @WithName("origin")
    String OriginHostname();

    @WithName("direct.url")
    String CMSDirectUrl();

}
