package io.github.shardmods.blood;

import com.intellij.openapi.project.Project;
import com.redhat.devtools.lsp4ij.LanguageServerFactory;
import com.redhat.devtools.lsp4ij.server.ProcessStreamConnectionProvider;
import com.redhat.devtools.lsp4ij.server.StreamConnectionProvider;
import java.util.List;

public final class BloodServerFactory implements LanguageServerFactory {
    @Override
    public StreamConnectionProvider createConnectionProvider(Project project) {
        return provider(project.getBasePath());
    }

    static ProcessStreamConnectionProvider provider(String root) {
        String executable = System.getenv("BLOOD_EXECUTABLE");
        if (executable == null || executable.isBlank()) {
            executable = "blood";
        }
        return new ProcessStreamConnectionProvider(List.of(executable, "lsp"), root) {};
    }
}
