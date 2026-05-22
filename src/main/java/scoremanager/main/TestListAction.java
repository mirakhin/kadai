package scoremanager.main; // 1. パッケージ名をプロジェクトの配置に修正

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bean.Subject; // Subject beanをインポート
import bean.Teacher;
import bean.Test;
import dao.ClassNumDao;
import dao.SubjectDao;
import dao.TestDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class TestListAction extends Action {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        // DAOの初期化
        TestDao testDao = new TestDao();
        ClassNumDao classNumDao = new ClassNumDao();
        SubjectDao subjectDao = new SubjectDao();

        // リクエストパラメータの取得
        String f1Str = request.getParameter("f1"); // 入学年度
        String f2 = request.getParameter("f2");    // クラス番号
        String f3 = request.getParameter("f3");    // 科目コード
        String f4Str = request.getParameter("f4"); // 回数

        int f1 = 0;
        int f4 = 0;

        if (f1Str != null && !f1Str.isEmpty()) {
            f1 = Integer.parseInt(f1Str);
        }
        if (f4Str != null && !f4Str.isEmpty()) {
            f4 = Integer.parseInt(f4Str);
        }

        // 3. ドロップダウンリスト用データの取得 (DAOの正確なメソッド名に合わせる)
        // ※ もしDAO側が getEntYearSet のように大文字始まりならそちらに合わせてください
        List<Integer> entYear = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = currentYear - 10; i <= currentYear; i++) {
            entYear.add(i);
        }

        // クラス一覧の取得
        List<String> classNum = classNumDao.filter(teacher.getSchool());
        List<Subject> subjects = subjectDao.filter(teacher.getSchool());
        
        List<Integer> times = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            times.add(i);
        }

        // ----------------------------------------------------
        // 2. 検索条件フィルタ処理
        // ----------------------------------------------------
        Map<String, String> errors = new HashMap<>();
        List<Test> list = null;

        // 検索ボタンが押された場合 (入学年度の選択パラメータが存在するとき)
        if (f1Str != null) {
            if (f1 == 0) {
                errors.put("f1", "入学年度を選択してください。");
            } else {
                // SubjectDaoから、画面で選択された科目コード(f3)に対応するSubject beanを取得
                Subject subject = subjectDao.get(f3, teacher.getSchool());
                
                // TestDaoのfilterメソッドの引数に合わせて呼び出し
                // (int, String, Subject, int, School)
                list = testDao.filter(f1, f2, subject, f4, teacher.getSchool());
            }
        }

        // ----------------------------------------------------
        // 3. JSPへのリクエスト属性セット
        // ----------------------------------------------------
        request.setAttribute("f1", f1);
        request.setAttribute("f2", f2);
        request.setAttribute("f3", f3);
        request.setAttribute("f4", f4);
        
        request.setAttribute("ent_year_set", entYear);
        request.setAttribute("class_num", classNum); 
        request.setAttribute("errors", errors);
        request.setAttribute("list", list);
        request.setAttribute("subjects", subjects);
        request.setAttribute("time", times);

        // JSPへフォワード
        request.getRequestDispatcher("test_list.jsp").forward(request, response);
    }
}