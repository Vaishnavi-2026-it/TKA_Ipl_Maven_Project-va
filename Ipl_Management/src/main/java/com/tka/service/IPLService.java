package com.tka.service;

import java.util.List;

import com.tka.dao.IPLDao;

import com.tka.entity.Player;

public class IPLService {

    IPLDao dao = new IPLDao();

    public List<Player> getAllPlayers() {
        return dao.getAllPlayers();
    }

    public boolean addPlayer(Player p) {
        return dao.addPlayer(p);
    }

    public boolean updatePlayer(Player p) {
        return dao.updatePlayer(p);
    }

    public boolean deletePlayer(int pid) {
        return dao.deletePlayer(pid);
    }
    
    public List<Player> getPlayersByTeam(String team) {

        return dao.getPlayersByTeam(team);

    }

    public Player searchPlayerById(int pid) {

        return dao.searchPlayerById(pid);

    }
}