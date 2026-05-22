package scoremanager.main;

import java.util.HashMap;
import java.util.Map;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class SubjectCreateExecuteAction extends Action {

    @Override
    public void execute(HttpServletRequest req,
            HttpServletResponse res) throws Exception {

        // セッション取得
        HttpSession session = req.getSession();

        // ログインユーザー取得
        Teacher teacher =
                (Teacher) session.getAttribute("user");

        // パラメータ取得
        String subject_cd =
                req.getParameter("cd");

        String subject_name =
                req.getParameter("name");

        // エラー用
        Map<String, String> errors =
                new HashMap<>();

        // DAO
        SubjectDao subjectDao =
                new SubjectDao();

        // Subject生成
        Subject subject =
                new Subject();

        // 重複チェック
        if (subjectDao.get(
                subject_cd,
                teacher.getSchool()) != null) {

            errors.put(
                    "1",
                    "科目コードが重複しています");

            req.setAttribute(
                    "errors",
                    errors);

        } else {

            // 値セット
            subject.setCd(subject_cd);

            subject.setName(subject_name);

            subject.setSchool(
                    teacher.getSchool());

            // 登録
            subjectDao.save(subject);
        }

        // リクエストへセット
        req.setAttribute("cd", subject_cd);

        req.setAttribute("name", subject_name);

        // フォワード
        if (errors.isEmpty()) {

            req.getRequestDispatcher(
                    "subject_create_done.jsp")
                    .forward(req, res);

        } else {

            req.getRequestDispatcher(
                    "subject_create.jsp")
                    .forward(req, res);
        }
    }
}