package com.tka.controller;

import java.util.List;

import com.tka.entity.Player;
import com.tka.service.IPLService;

public class IPLController {

    IPLService service = new IPLService();

    // Display All Players
    public List<Player> getAllPlayers() {
        return service.getAllPlayers();
    }

    // Insert Player
    public boolean addPlayer(Player p) {
        return service.addPlayer(p);
    }

    // Update Player
    public boolean updatePlayer(Player p) {
        return service.updatePlayer(p);
    }

    // Delete Player
    public boolean deletePlayer(int pid) {
        return service.deletePlayer(pid);
    }
    
    public List<Player> getPlayersByTeam(String team) {

        return service.getPlayersByTeam(team);

    }

    public Player searchPlayerById(int pid) {

        return service.searchPlayerById(pid);

    }
}