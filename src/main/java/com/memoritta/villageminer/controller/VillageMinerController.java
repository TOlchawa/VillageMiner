package com.memoritta.villageminer.controller;

import com.memoritta.villageminer.VillageMinerPlugin;
import com.memoritta.villageminer.util.VillageMinerUtils;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class VillageMinerController extends BukkitRunnable implements VillageMinerListener {

    public static final String FOLLOW_MODE = "FOLLOW";
    private final VillageMinerPlugin villageMinerPlugin;
    private final VillageMinerUtils utils;
    private static final List<Villager> miners = new LinkedList<>();

    public VillageMinerController(VillageMinerPlugin villageMinerPlugin, VillageMinerUtils utils) {
        this.villageMinerPlugin = villageMinerPlugin;
        this.utils = utils;
    }

    @Override
    public void run() {
        miners.forEach(miner -> {
            if (miner.isDead()) {
                miners.remove(miner);
            } else {
                String mode = miner.getPersistentDataContainer().get(VillageMinerPlugin.modeAttributeKey, PersistentDataType.STRING);
                if (!FOLLOW_MODE.equalsIgnoreCase(mode)) {
                    Integer time = miner.getPersistentDataContainer().get(VillageMinerPlugin.miningTimeAttributeKey, PersistentDataType.INTEGER);
                    if (time != null && time > 0) {
                        Location minerLocation = utils.calculateVillagerLocation(miner);
                        miner.teleport(minerLocation);
                    }
                }
            }
        });
    }

    @Override
    public void register(Villager miner) {
        miners.add(miner);
    }

    @Override
    public void killMiners(Player owner) {
        Set<Villager> killed = new HashSet<>();
        String playerUniqueId = owner.getUniqueId().toString();
        villageMinerPlugin.getLogger().finest("killing all miners for: " + playerUniqueId);
        miners.forEach(miner -> {
            String minerOwnerUniqueId = miner.getPersistentDataContainer().get(VillageMinerPlugin.ownerMinerAttributeKey, PersistentDataType.STRING);

            if (minerOwnerUniqueId == null || playerUniqueId.equalsIgnoreCase(minerOwnerUniqueId)) {
                killed.add(miner);
                miner.remove();
            }
        });
        miners.removeAll(killed);
    }


    public void followOwner(Player owner) {
        String playerUniqueId = owner.getUniqueId().toString();
        miners.forEach(miner -> {
            String minerOwnerUniqueId = miner.getPersistentDataContainer().get(VillageMinerPlugin.ownerMinerAttributeKey, PersistentDataType.STRING);
            if (minerOwnerUniqueId == null || playerUniqueId.equalsIgnoreCase(minerOwnerUniqueId)) {
                miner.setTarget(owner);
                miner.getPersistentDataContainer().set(VillageMinerPlugin.modeAttributeKey, PersistentDataType.STRING, FOLLOW_MODE);
            }
        });
    }

    public void unfollowOwner(Player owner) {
        String playerUniqueId = owner.getUniqueId().toString();
        miners.forEach(miner -> {
            String minerOwnerUniqueId = miner.getPersistentDataContainer().get(VillageMinerPlugin.ownerMinerAttributeKey, PersistentDataType.STRING);
            if (minerOwnerUniqueId == null || playerUniqueId.equalsIgnoreCase(minerOwnerUniqueId)) {
                miner.setTarget(null);
                miner.getPersistentDataContainer().set(VillageMinerPlugin.modeAttributeKey, PersistentDataType.STRING, "WORK");
            }
        });
    }

}
