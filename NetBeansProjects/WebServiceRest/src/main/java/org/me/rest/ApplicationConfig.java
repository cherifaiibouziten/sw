package org.me.rest;

import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

/** Déclare le préfixe /webresources et les classes ressources. */
@ApplicationPath("webresources")
public class ApplicationConfig extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(GenericResource.class);
        classes.add(CalculResource.class);
        classes.add(StateResource.class);
        return classes;
    }
}
