package bean;

import java.io.Serializable;

public class User implements Serializable {
	private boolean isAuthenticated;

	/**
	 * @return isAuthenticated
	 */
	public boolean isAuthenticated() {
		return isAuthenticated;
	}

	/**
	 * @param isAuthenticated セットする isAuthenticated
	 */
	public void setAuthenticated(boolean isAuthenticated) {
		this.isAuthenticated = isAuthenticated;
	}

	public School getSchool() {
		// TODO 自動生成されたメソッド・スタブ
		return null;
	}
}