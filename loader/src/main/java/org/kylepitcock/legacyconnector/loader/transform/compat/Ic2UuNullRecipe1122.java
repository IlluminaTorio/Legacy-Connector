package org.kylepitcock.legacyconnector.loader.transform.compat;

import org.kylepitcock.legacyconnector.loader.LegacyVersion;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/** IC2's UU graph must ignore unresolved recipe stacks instead of constructing LeanItemStack(null). */
public final class Ic2UuNullRecipe1122 {
    private Ic2UuNullRecipe1122() {}

    public static int apply(ClassNode node, LegacyVersion version) {
        if (version != LegacyVersion.V1_12_2 || !node.name.equals("ic2/core/uu/RecipeUtil")) return 0;
        for (MethodNode method : node.methods) {
            if (!method.name.equals("convertOutputs") || !method.desc.startsWith("(Ljava/util/Collection;)")) continue;
            VarInsnNode stack = null;
            JumpInsnNode loop = null;
            for (var instruction : method.instructions) {
                if (instruction instanceof VarInsnNode local && local.getOpcode() == Opcodes.ASTORE && local.var == 3) stack = local;
                if (instruction instanceof JumpInsnNode jump && jump.getOpcode() == Opcodes.GOTO) loop = jump;
            }
            if (stack == null || loop == null) return 0;
            InsnList guard = new InsnList();
            guard.add(new VarInsnNode(Opcodes.ALOAD, 3));
            guard.add(new JumpInsnNode(Opcodes.IFNULL, loop.label));
            method.instructions.insert(stack, guard);
            method.maxStack = Math.max(method.maxStack, 3);
            return 1;
        }
        return 0;
    }
}
