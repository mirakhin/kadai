package bean;

import java.io.Serializable;

public class Test implements Serializable {
	private String studentno;
	private String subjectcd;
	private int no;
	private int points;
	private String classNum;
	/**
	 * @return studentno
	 */
	public String getStudentno() {
		return studentno;
	}
	/**
	 * @param studentno セットする studentno
	 */
	public void setStudentno(String studentno) {
		this.studentno = studentno;
	}
	/**
	 * @return subjectcd
	 */
	public String getSubjectcd() {
		return subjectcd;
	}
	/**
	 * @param subjectcd セットする subjectcd
	 */
	public void setSubjectcd(String subjectcd) {
		this.subjectcd = subjectcd;
	}
	/**
	 * @return no
	 */
	public int getNo() {
		return no;
	}
	/**
	 * @param no セットする no
	 */
	public void setNo(int no) {
		this.no = no;
	}
	/**
	 * @return points
	 */
	public int getPoints() {
		return points;
	}
	/**
	 * @param points セットする points
	 */
	public void setPoints(int points) {
		this.points = points;
	}
	/**
	 * @return classNum
	 */
	public String getClassNum() {
		return classNum;
	}
	/**
	 * @param classNum セットする classNum
	 */
	public void setClassNum(String classNum) {
		this.classNum = classNum;
	}
	
	

}