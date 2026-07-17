package com.tka.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Player;
import com.tka.utitlity.DBUtility;

public class IPLDao {

    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    // SELECT

    public List<Player> getAllPlayers() {

        List<Player> playerDB = new ArrayList<>();

        String query = "select * from player";

        try {

            conn = DBUtility.getConnection();

            pst = conn.prepareStatement(query);

            rs = pst.executeQuery();

            while (rs.next()) {

                Player p = new Player(
                        rs.getInt("pid"),
                        rs.getInt("jersey_no"),
                        rs.getString("player_name"),
                        rs.getString("team_name"),
                        rs.getInt("runs"),
                        rs.getInt("wickets"));

                playerDB.add(p);
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return playerDB;
    }

    // INSERT

    public boolean addPlayer(Player p) {

        boolean status = false;

        String query = "insert into player values(?,?,?,?,?,?)";

        try {

            conn = DBUtility.getConnection();

            pst = conn.prepareStatement(query);

            pst.setInt(1, p.getPid());
            pst.setInt(2, p.getJerseyNo());
            pst.setString(3, p.getPname());
            pst.setString(4, p.getTeam());
            pst.setInt(5, p.getRuns());
            pst.setInt(6, p.getWickets());

            int ack = pst.executeUpdate();

            if (ack > 0) {
                status = true;
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    ///search by team
    /// 
    public List<Player> getPlayersByTeam(String team) {

        List<Player> list = new ArrayList<>();

        String query = "select * from player where team_name=?";

        try {

            conn = DBUtility.getConnection();

            pst = conn.prepareStatement(query);

            pst.setString(1, team);

            rs = pst.executeQuery();

            while (rs.next()) {

                Player p = new Player(
                        rs.getInt("pid"),
                        rs.getInt("jersey_no"),
                        rs.getString("player_name"),
                        rs.getString("team_name"),
                        rs.getInt("runs"),
                        rs.getInt("wickets"));

                list.add(p);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    
    //serach by player id
    public Player searchPlayerById(int pid) {

        Player p = null;

        String query = "select * from player where pid=?";

        try {

            conn = DBUtility.getConnection();

            pst = conn.prepareStatement(query);

            pst.setInt(1, pid);

            rs = pst.executeQuery();

            if (rs.next()) {

                p = new Player(
                        rs.getInt("pid"),
                        rs.getInt("jersey_no"),
                        rs.getString("player_name"),
                        rs.getString("team_name"),
                        rs.getInt("runs"),
                        rs.getInt("wickets"));
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return p;
    }
    // UPDATE

    public boolean updatePlayer(Player p) {

        boolean status = false;

        String query = "update player set jersey_no=?, player_name=?, team_name=?, runs=?, wickets=? where pid=?";

        try {

            conn = DBUtility.getConnection();

            pst = conn.prepareStatement(query);

            pst.setInt(1, p.getJerseyNo());
            pst.setString(2, p.getPname());
            pst.setString(3, p.getTeam());
            pst.setInt(4, p.getRuns());
            pst.setInt(5, p.getWickets());
            pst.setInt(6, p.getPid());

            int ack = pst.executeUpdate();

            if (ack > 0) {
                status = true;
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // DELETE

    public boolean deletePlayer(int pid) {

        boolean status = false;

        String query = "delete from player where pid=?";

        try {

            conn = DBUtility.getConnection();

            pst = conn.prepareStatement(query);

            pst.setInt(1, pid);

            int ack = pst.executeUpdate();

            if (ack > 0) {
                status = true;
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

	
}