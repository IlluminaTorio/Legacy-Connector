package org.kylepitcock.legacyconnector.loader.transform.compat;

import java.util.List;
import org.kylepitcock.legacyconnector.loader.LegacyVersion;
import org.objectweb.asm.tree.ClassNode;

/** Localized compatibility rewrites for Forge 1.12.2 mods. */
public final class CompatFixes1122 {
    private CompatFixes1122() {}

    public static void apply(ClassNode node, LegacyVersion version, List<String> notes) {
        if (Ic2UuNullRecipe1122.apply(node, version) > 0) notes.add("IC2 UU graph skips unresolved null recipe stacks");
    }
}
