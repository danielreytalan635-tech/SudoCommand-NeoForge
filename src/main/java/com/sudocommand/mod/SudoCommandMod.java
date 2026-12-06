package com.sudocommand.mod;

import net.neoforged.fml.common.Mod;

@Mod(SudoCommandMod.MOD_ID)
public class SudoCommandMod {
    public static final String MOD_ID = "sudocommand";

    public SudoCommandMod() {
        // Nothing to register here: the command is registered via @EventBusSubscriber in SudoCommand.
    }
}
