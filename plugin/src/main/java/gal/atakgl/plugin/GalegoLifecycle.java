package gal.atakgl.plugin;

import android.content.Context;

import com.atak.plugins.impl.AbstractPluginLifecycle;

/** Punto de entrada que ATAK carga desde assets/plugin.xml. */
public class GalegoLifecycle extends AbstractPluginLifecycle {

    public GalegoLifecycle(Context ctx) {
        super(ctx, new GalegoMapComponent());
    }
}
