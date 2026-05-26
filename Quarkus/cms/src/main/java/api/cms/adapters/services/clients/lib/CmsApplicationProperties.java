package api.cms.adapters.services.clients.lib;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithName;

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
