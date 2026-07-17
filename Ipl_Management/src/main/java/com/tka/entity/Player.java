package com.tka.entity;

public class Player {

    private int pid;
    private int jerseyNo;
    private String pname;
    private String team;
    private int runs;
    private int wickets;

    public Player() {

    }

    public Player(int pid, int jerseyNo, String pname, String team, int runs, int wickets) {
        this.pid = pid;
        this.jerseyNo = jerseyNo;
        this.pname = pname;
        this.team = team;
        this.runs = runs;
        this.wickets = wickets;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public int getJerseyNo() {
        return jerseyNo;
    }

    public void setJerseyNo(int jerseyNo) {
        this.jerseyNo = jerseyNo;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public int getWickets() {
        return wickets;
    }

    public void setWickets(int wickets) {
        this.wickets = wickets;
    }

    @Override
    public String toString() {
        return pid + " " + jerseyNo + " " + pname + " " + team + " " + runs + " " + wickets;
    }
}