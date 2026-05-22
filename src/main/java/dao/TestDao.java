package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;
import bean.Subject;
import bean.Test;

public class TestDao extends Dao {

	private String baseSql = "select * from test ";

	// 1件取得
	public Test get(Student student, Subject subject, School school, int no) throws Exception {

		Test test = null;

		Connection connection = getConnection();

		PreparedStatement statement = null;

		try {

			statement = connection.prepareStatement(
				"select * from test where student_no=? and subject_cd=? and school_cd=? and no=?");

			statement.setString(1, student.getNo());
			statement.setString(2, subject.getCd());
			statement.setString(3, school.getCd());
			statement.setInt(4, no);

			ResultSet rSet = statement.executeQuery();

			if (rSet.next()) {

				test = new Test();

				test.setStudentno(rSet.getString("student_no"));
				test.setSubjectcd(rSet.getString("subject_cd"));
				test.setNo(rSet.getInt("no"));
				test.setPoints(rSet.getInt("point"));
				test.setClassNum(rSet.getString("class_num"));
			}

		} catch (Exception e) {
			throw e;

		} finally {

			if (statement != null) {
				try {
					statement.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}

			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}
		}

		return test;
	}

	// ResultSet → List<Test>
	private List<Test> postFilter(ResultSet rSet, School school) throws Exception {

		List<Test> list = new ArrayList<>();

		while (rSet.next()) {

			Test test = new Test();

			test.setStudentno(rSet.getString("student_no"));
			test.setSubjectcd(rSet.getString("subject_cd"));
			test.setNo(rSet.getInt("no"));
			test.setPoints(rSet.getInt("point"));
			test.setClassNum(rSet.getString("class_num"));

			list.add(test);
		}

		return list;
	}

	// 検索
	public List<Test> filter(int entYear,String classNum, Subject subject, int num, School school) throws Exception {

		List<Test> list = new ArrayList<>();

		Connection connection = getConnection();

		PreparedStatement statement = null;

		ResultSet rSet = null;

		String sql =
			"select t.* " +
			"from test t " +
			"inner join student s on t.student_no = s.no " +
			"where s.ent_year = ? " +
			"and s.class_num = ? " +
			"and t.subject_cd = ? " +
			"and t.no = ? " +
			"and t.school_cd = ? " +
			"order by t.student_no asc";

		try {

			statement = connection.prepareStatement(sql);

			statement.setInt(1, entYear);
			statement.setString(2, classNum);
			statement.setString(3, subject.getCd());
			statement.setInt(4, num);
			statement.setString(5, school.getCd());

			rSet = statement.executeQuery();

			list = postFilter(rSet, school);

		} catch (Exception e) {
			throw e;

		} finally {

			if (rSet != null) {
				try {
					rSet.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}

			if (statement != null) {
				try {
					statement.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}

			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}
		}

		return list;
	}

	// 保存
	public boolean save(List<Test> list) throws Exception {

		Connection connection = getConnection();

		boolean result = true;

		try {

			connection.setAutoCommit(false);

			for (Test test : list) {

				if (!save(test, connection)) {
					result = false;
				}
			}

			if (result) {
				connection.commit();
			} else {
				connection.rollback();
			}

		} catch (Exception e) {

			connection.rollback();

			throw e;

		} finally {

			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}
		}

		return result;
	}

	// 1件保存
	public boolean save(Test test, Connection connection) throws Exception {

		PreparedStatement statement = null;

		int count = 0;

		try {

			statement = connection.prepareStatement(
				"merge into test " +
				"(student_no, subject_cd, school_cd, no, point, class_num) " +
				"key(student_no, subject_cd, school_cd, no) " +
				"values(?, ?, ?, ?, ?, ?)");

			statement.setString(1, test.getStudentno());
			statement.setString(2, test.getSubjectcd());
			statement.setString(3, "oom"); // school_cd
			statement.setInt(4, test.getNo());
			statement.setInt(5, test.getPoints());
			statement.setString(6, test.getClassNum());

			count = statement.executeUpdate();

		} catch (Exception e) {
			throw e;

		} finally {

			if (statement != null) {
				try {
					statement.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}
		}

		return count > 0;
	}

	public void update(int studentNo, String subject, int count, int point) throws Exception {

	    String sql = "UPDATE test "
	               + "SET point = ? "
	               + "WHERE student_no = ? AND subject_cd = ? AND count = ?";

	    try (Connection con = getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, point);
	        ps.setInt(2, studentNo);
	        ps.setString(3, subject);
	        ps.setInt(4, count);

	        ps.executeUpdate();
	    }
	}

}