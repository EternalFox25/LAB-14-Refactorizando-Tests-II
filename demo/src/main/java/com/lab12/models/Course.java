package com.lab12.models;

public class Course {
    private String title;
	private int duration;
	private String professor;

    /**
	 * @param title
	 * @param duration
     * @param professor
	 */
    public Course(String title, int duration, String professor) {
		this.title = title;
		this.duration = duration;
		this.professor = professor;
	}

    /**
	 * @param title
	 * @param duration
	 */
    public Course(String title, int duration) {
		this.title = title;
		this.duration = duration;
		this.professor = "Unassigned";
	}
    
    /**
	 * @param title
	 */
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * @param duration
	 */
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}


	/**
	 * @param professor
	 */
	public String getProfessor() {
		return professor;
	}

	public void setProfessor(String professor) {
		this.professor = professor;
	}

	public String showInformation() {
		return title + "(" + duration + " hs) - Professor: " + professor;
	}
}
