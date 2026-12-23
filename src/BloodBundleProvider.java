package io.github.shardmods.blood;

import com.intellij.ide.plugins.cl.PluginAwareClassLoader;
import java.util.List;
import java.util.Set;
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider;

public final class BloodBundleProvider implements TextMateBundleProvider {
    @Override
    public List<PluginBundle> getBundles() {
        var loader = (PluginAwareClassLoader) getClass().getClassLoader();
        var bundle = loader.getPluginDescriptor().getPluginPath().resolve("bundle");
        return List.of(new PluginBundle("Blood", bundle));
    }

    // Newer TextMate versions can load the bundle lazily.
    public Set<String> getExtensions() {
        return Set.of("blood");
    }
}
