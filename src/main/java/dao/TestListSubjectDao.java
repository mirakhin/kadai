package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bean.School;
import bean.TestListSubject;

public class TestListSubjectDao extends Dao {

    public List<TestListSubject> filter(
            int entYear,
            String classNum,
            String subjectCd,
            School school) throws Exception {

        List<TestListSubject> list = new ArrayList<>();

        Connection connection = getConnection();

        PreparedStatement statement = null;

        ResultSet rSet = null;

        try {

            String sql =
                "select s.ent_year, " +
                "s.no as student_no, " +
                "s.name as student_name, " +
                "s.class_num, " +
                "t.no as test_no, " +
                "t.point " +
                "from student s " +
                "left join test t " +
                "on s.no = t.student_no " +
                "and t.subject_cd = ? " +
                "where s.ent_year = ? " +
                "and s.class_num = ? " +
                "and s.school_cd = ? " +
                "order by s.no asc, t.no asc";

            statement = connection.prepareStatement(sql);

            statement.setString(1, subjectCd);
            statement.setInt(2, entYear);
            statement.setString(3, classNum);
            statement.setString(4, school.getCd());

            rSet = statement.executeQuery();

            String currentStudentNo = "";

            TestListSubject testListSubject = null;

            while (rSet.next()) {

                String studentNo = rSet.getString("student_no");

                if (!studentNo.equals(currentStudentNo)) {

                    testListSubject = new TestListSubject();

                    testListSubject.setEntYear(
                        rSet.getInt("ent_year")
                    );

                    testListSubject.setStudentNo(studentNo);

                    testListSubject.setStudentName(
                        rSet.getString("student_name")
                    );

                    testListSubject.setClassNum(
                        rSet.getString("class_num")
                    );

                    Map<Integer, Integer> points = new HashMap<>();

                    testListSubject.setPoints(points);

                    list.add(testListSubject);

                    currentStudentNo = studentNo;
                }

                int testNo = rSet.getInt("test_no");
                int point = rSet.getInt("point");

                if (testNo > 0) {
                    testListSubject.getPoints().put(testNo, point);
                }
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