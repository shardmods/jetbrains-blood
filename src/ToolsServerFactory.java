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
        return provider(project.getBasePath(), toolsDirectory(), "tools.cjs", AnalyzerToggle.enabled(project));
    }

    static Path toolsDirectory() {
        var loader = (PluginAwareClassLoader) ToolsServerFactory.class.getClassLoader();
        return loader.getPluginDescriptor().getPluginPath().resolve("tools");
    }

    static ProcessStreamConnectionProvider provider(String root, Path tools, String script) {
        return provider(root, tools, script, false);
    }

    static ProcessStreamConnectionProvider provider(String root, Path tools, String script, boolean analyzer) {
        String node = System.getenv("BLOOD_NODE");
        if (node == null || node.isBlank()) node = "node";
        var args = new java.util.ArrayList<>(List.of(node, tools.resolve(script).toString()));
        if (analyzer) args.add("--analyzer");
        return new ProcessStreamConnectionProvider(args, root) {};
    }
}
