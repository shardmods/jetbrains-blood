package io.github.shardmods.blood;

import com.intellij.ide.util.PropertiesComponent;
import com.intellij.openapi.actionSystem.ActionUpdateThread;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.ToggleAction;
import com.intellij.openapi.project.Project;
import com.redhat.devtools.lsp4ij.LanguageServerManager;

public final class AnalyzerToggle extends ToggleAction {
    private static final String KEY = "shardmods.blood.useAnalyzer";

    static boolean enabled(Project project) {
        return project != null && PropertiesComponent.getInstance(project).getBoolean(KEY, false);
    }

    @Override public ActionUpdateThread getActionUpdateThread() { return ActionUpdateThread.BGT; }
    @Override public boolean isSelected(AnActionEvent event) { return enabled(event.getProject()); }

    @Override public void setSelected(AnActionEvent event, boolean state) {
        Project project = event.getProject();
        if (project == null) return;
        PropertiesComponent.getInstance(project).setValue(KEY, state, false);
        var manager = LanguageServerManager.getInstance(project);
        for (String id : new String[]{"shardmods.blood", "shardmods.blood.tools"})
            manager.start(id, new LanguageServerManager.StartOptions().setForceRestart(true));
    }
}
