package autismclient.modules;

import java.util.List;

public final class ModuleRegistry {
    public static final SafeWalkModule SAFE_WALK = new SafeWalkModule();

    private static final List<Module> MODULES = List.of(
        new AutoSprintModule(),
        new AirJumpModule(),
        SAFE_WALK,
        new AutoTotemModule(),
        new FullbrightModule()
    );

    private ModuleRegistry() {}

    public static List<Module> all() { return MODULES; }
}
