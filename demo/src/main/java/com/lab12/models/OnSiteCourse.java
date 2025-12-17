package com.lab12.models;

public class OnSiteCourse extends Course{
    	private int room, maxQuota;

	/**
	 * 
	 * @param title
	 * @param duration
     * @param professor
	 * @param room
     * @param maxQuota
	 */
	public OnSiteCourse(String title, int duration, String professor, int room, int maxQuota) {
		super(title, duration, professor);
		this.room = room;
        this.maxQuota = maxQuota;
	}
    public OnSiteCourse(String title, int duration, int room, int maxQuota) {
		super(title, duration);
		this.room = room;
        this.maxQuota = maxQuota;
	}

	/**
	 * @param room
	 */
	public int getRoom() {
		return room;
	}
	public void setRoom(int room) {
		this.room = room;
	}
    /**
	 * @param maxQuota
	 */
	public int getMaxQuota() {
		return maxQuota;
	}
	public void setMaxQuota(int maxQuota) {
		this.maxQuota = maxQuota;
	}

	@Override()
	public String showInformation() {
		return "[On Site] " + super.showInformation() + " Room: " + room + " Quota: " + maxQuota;
	}
}
