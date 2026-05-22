package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.TestListStudent;

public class TestListStudentDao extends Dao {

    public List<TestListStudent> filter(String studentNo) throws Exception {

        List<TestListStudent> list = new ArrayList<>();

        Connection connection = getConnection();

        PreparedStatement statement = null;

        ResultSet rSet = null;

        try {

            String sql =
                "select s.name as subject_name, " +
                "s.cd as subject_cd, " +
                "t.no, " +
                "t.point " +
                "from test t " +
                "inner join subject s on t.subject_cd = s.cd " +
                "where t.student_no = ? " +
                "order by s.cd, t.no";

            statement = connection.prepareStatement(sql);

            statement.setString(1, studentNo);

            rSet = statement.executeQuery();

            while (rSet.next()) {

                TestListStudent testListStudent = new TestListStudent();

                testListStudent.setSubjectName(
                    rSet.getString("subject_name")
                );

                testListStudent.setSubjectCd(
                    rSet.getString("subject_cd")
                );

                testListStudent.setNum(
                    rSet.getInt("no")
                );

                testListStudent.setPoint(
                    rSet.getInt("point")
                );

                list.add(testListStudent);
            }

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
}