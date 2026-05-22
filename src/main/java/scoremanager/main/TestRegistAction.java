package scoremanager.main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bean.Subject;
import bean.Teacher;
import bean.Test;
import dao.SubjectDao;
import dao.TestDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class TestRegistAction extends Action {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {

        request.setCharacterEncoding("UTF-8");

        String[] studentNos = request.getParameterValues("student_no");
        String[] points = request.getParameterValues("point");
        String subject = request.getParameter("subject");
        String countStr = request.getParameter("count");

        Map<String, String> errors = new HashMap<>();

        // count の null 対策
        int count = 0;
        try {
            count = Integer.parseInt(countStr);
        } catch (Exception e) {
            errors.put("system", "回数情報が正しく取得できませんでした。もう一度検索してください。");
        }

        // ★ バリデーション（0〜100 & 数値チェック）
        if (points != null) {
            for (int i = 0; i < points.length; i++) {

                String pStr = points[i];

                if (pStr == null || pStr.isEmpty()) {
                    errors.put(studentNos[i], "点数を入力してください。");
                    continue;
                }

                try {
                    int p = Integer.parseInt(pStr);

                    if (p < 0 || p > 100) {
                        errors.put(studentNos[i], "点数は 0〜100 の範囲で入力してください。");
                    }

                } catch (NumberFormatException e) {
                    errors.put(studentNos[i], "点数は数値で入力してください。");
                }
            }
        } else {
            errors.put("system", "点数データが送信されていません。");
        }

        // ★ エラーがある → test_list.jsp に戻す
        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);

            // 再表示のために必要な値を戻す
            request.setAttribute("f3", subject);
            request.setAttribute("f4", count);

            // list を再取得
            TestDao testDao = new TestDao();
            SubjectDao subjectDao = new SubjectDao();
            Teacher teacher = (Teacher) request.getSession().getAttribute("user");
            Subject sub = subjectDao.get(subject, teacher.getSchool());
            List<Test> list = testDao.filter(0, null, sub, count, teacher.getSchool());

            request.setAttribute("list", list);

            request.getRequestDispatcher("test_list.jsp").forward(request, response);
            return;
        }

        // ★ エラーなし → DB 更新
        TestDao dao = new TestDao();
        for (int i = 0; i < studentNos.length; i++) {
            int no = Integer.parseInt(studentNos[i]);
            int point = Integer.parseInt(points[i]);
            dao.update(no, subject, count, point);
        }

        // ★ 登録完了画面へ遷移
        response.sendRedirect("test_register.jsp");
    }
}
