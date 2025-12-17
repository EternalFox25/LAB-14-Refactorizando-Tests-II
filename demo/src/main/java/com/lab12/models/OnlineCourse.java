
package com.lab12.models;

public class OnlineCourse extends Course{
	private String platform;

	/**
	 * 
	 * @param title
	 * @param duration
     * @param professor
	 * @param platform
	 */
	public OnlineCourse(String title, int duration, String professor, String platform) {
		super(title, duration, professor);
		this.platform = platform;
	}

    public OnlineCourse(String title, int duration, String platform) {
		super(title, duration);
		this.platform = platform;
	}
	/**
	 * @param platform
	 */
	public String getPlatform() {
		return platform;
	}
	public void setPlatform(String platform) {
		this.platform = platform;
	}

	@Override()
	public String showInformation() {
		return "[Online] " + super.showInformation() + " - Platform: " + platform;
	}
}
