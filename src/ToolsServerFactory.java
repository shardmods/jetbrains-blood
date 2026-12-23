package io.github.shardmods.blood;

import com.intellij.ide.plugins.cl.PluginAwareClassLoader;
import com.intellij.openapi.project.Project;
import com.redhat.devtools.lsp4ij.LanguageServerFactory;
import com.redhat.devtools.lsp4ij.server.ProcessStreamConnectionProvider;
import com.redhat.devtools.lsp4ij.server.StreamConnectionProvider;
import java.nio.file.Path;
import java.util.List;

public final class ToolsServerFactory implements LanguageServerFactory {
    @Override
    public StreamConnectionProvider createConnectionProvider(Project project) {
        return provider(project.getBasePath(), toolsDirectory(), "tools.cjs");
    }

    static Path toolsDirectory() {
        var loader = (PluginAwareClassLoader) ToolsServerFactory.class.getClassLoader();
        return loader.getPluginDescriptor().getPluginPath().resolve("tools");
    }

    static ProcessStreamConnectionProvider provider(String root, Path tools, String script) {
        String node = System.getenv("BLOOD_NODE");
        if (node == null || node.isBlank()) node = "node";
        return new ProcessStreamConnectionProvider(List.of(node, tools.resolve(script).toString()), root) {};
    }
}
