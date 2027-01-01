package com.gamingmesh.jobs.container;

public class PlayerPoints {

    private double current = 0D;
    private double total = 0D;
    private int dbId = 0;

    public PlayerPoints() {
    }

    public PlayerPoints(double points, double total) {
	this.current = Double.isFinite(points) ? points : 0D;
	this.total = Double.isFinite(total) ? total : 0D;
    }

    public void addPoints(double points) {
	if (!Double.isFinite(points))
	    return;
	current += points;
	total += points;
    }

    public void setPoints(double points) {
	if (!Double.isFinite(points))
	    return;
	current = points;
	if (current > total)
	    total = current;
    }

    public void takePoints(double points) {
	if (!Double.isFinite(points) || points <= 0D)
	    return;
	current -= points;
    }

    public boolean havePoints(double points) {
	return Double.isFinite(points) && Double.isFinite(current) && points >= 0D && current >= points;
    }

    public double getCurrentPoints() {
	return current;
    }

    public double getTotalPoints() {
	return total;
    }

    public void setTotalPoints(double total) {
	if (!Double.isFinite(total))
	    return;
	this.total = total;
    }

    public int getDbId() {
	return dbId;
    }

    public void setDbId(int dbId) {
	this.dbId = dbId;
    }
}
