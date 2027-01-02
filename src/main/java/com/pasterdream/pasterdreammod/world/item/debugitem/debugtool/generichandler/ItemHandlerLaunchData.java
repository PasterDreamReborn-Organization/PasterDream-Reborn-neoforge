package com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.generichandler;

import net.neoforged.neoforge.items.IItemHandler;

public record ItemHandlerLaunchData(IItemHandler handler, Runnable onChanged){}
