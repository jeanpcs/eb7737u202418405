package com.electromove.charging.platform.u202418405.shared.infrastructure.persistence.jpa.configuration.strategy;
 
 
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
 
 
import java.util.Locale;
 
 
/**
 * Physical naming strategy: snake_case for all objects and plural names for tables.
 *
 * @author Jean Pierre Condor Sandoval
 */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {
 
 
    @Override
    public Identifier toPhysicalCatalogName(Identifier name, JdbcEnvironment context) {
        return name;
    }
 
 
    @Override
    public Identifier toPhysicalSchemaName(Identifier name, JdbcEnvironment context) {
        return name;
    }
 
 
    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment context) {
        return convert(name, true);
    }
 
 
    @Override
    public Identifier toPhysicalSequenceName(Identifier name, JdbcEnvironment context) {
        return convert(name, false);
    }
 
 
    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment context) {
        return convert(name, false);
    }
 
 
    private Identifier convert(Identifier name, boolean pluralize) {
        if (name == null) return null;
        String snake = name.getText()
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
        return Identifier.toIdentifier(pluralize ? pluralize(snake) : snake, name.isQuoted());
    }
 
 
    private String pluralize(String word) {
        if (word.endsWith("s")) return word;
        if (word.length() > 1 && word.endsWith("y")
                && "aeiou".indexOf(word.charAt(word.length() - 2)) < 0) {
            return word.substring(0, word.length() - 1) + "ies";
        }
        return word + "s";
    }
}
