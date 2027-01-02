package com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.generichandler;

import net.neoforged.neoforge.energy.IEnergyStorage;

public record EnergyStorageLaunchData(IEnergyStorage handler, Runnable onChanged){}
