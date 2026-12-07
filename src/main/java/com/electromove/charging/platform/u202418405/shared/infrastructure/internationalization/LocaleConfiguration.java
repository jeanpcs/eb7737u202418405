package com.electromove.charging.platform.u202418405.shared.infrastructure.internationalization;
 
 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;
 
 
import java.util.List;
import java.util.Locale;
 
 
/**
 * Resolves the locale from Accept-Language. Supports en, en-US, es, es-PE; default is English.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Configuration
public class LocaleConfiguration {
 
 
    /**
     * @return locale resolver based on the Accept-Language header
     */
    @Bean
    public LocaleResolver localeResolver() {
        AcceptHeaderLocaleResolver resolver = new AcceptHeaderLocaleResolver();
        resolver.setDefaultLocale(Locale.ENGLISH);
        resolver.setSupportedLocales(List.of(
                Locale.ENGLISH, Locale.US, Locale.of("es"), Locale.of("es", "PE")));
        return resolver;
    }
}
