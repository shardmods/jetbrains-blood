package io.github.shardmods.blood;

import com.intellij.openapi.project.Project;
import com.redhat.devtools.lsp4ij.LanguageServerFactory;
import com.redhat.devtools.lsp4ij.server.ProcessStreamConnectionProvider;
import com.redhat.devtools.lsp4ij.server.StreamConnectionProvider;
import java.util.List;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public final class BloodServerFactory implements LanguageServerFactory {
    @Override
    public StreamConnectionProvider createConnectionProvider(Project project) {
        if (AnalyzerToggle.enabled(project) || "1".equals(System.getenv("BLOOD_ANALYZER")))
            return ToolsServerFactory.provider(project.getBasePath(), ToolsServerFactory.toolsDirectory(), "compiler.cjs", true);
        return provider(project.getBasePath());
    }

    static ProcessStreamConnectionProvider provider(String root) {
        String fork = System.getenv("BLOOD_SHARIFHSN_LSP");
        if (fork != null && !fork.isBlank()) {
            Path binary = Path.of(fork);
            if (binary.isAbsolute() && Files.isRegularFile(binary) && Files.isExecutable(binary)) {
                return new ProcessStreamConnectionProvider(List.of(fork, "lsp"), root) {};
            }
        }
        String executable = System.getenv("BLOOD_EXECUTABLE");
        if (executable == null || executable.isBlank()) {
            String name = File.separatorChar == '\\' ? "blood.exe" : "blood";
            for (String dir : System.getenv().getOrDefault("PATH", "").split(File.pathSeparator)) {
                if (!Path.of(dir).isAbsolute()) continue;
                Path file = Path.of(dir, name);
                if (Files.isRegularFile(file) && Files.isExecutable(file)) {
                    executable = file.toString();
                    break;
                }
            }
            if (executable == null || executable.isBlank()) {
                return ToolsServerFactory.provider(root, ToolsServerFactory.toolsDirectory(), "compiler.cjs");
            }
        }
        return new ProcessStreamConnectionProvider(List.of(executable, "lsp"), root) {};
    }
}
