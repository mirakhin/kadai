<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:import url="/common/base.jsp">
    <c:param name="title">登録完了</c:param>

    <c:param name="content">
        <section class="me-4">
            <h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">
                登録が完了しました
            </h2>

            <div class="alert alert-success">
                点数の登録が正常に完了しました。
            </div>

            <a href="TestList.action" class="btn btn-secondary">
                成績一覧に戻る
            </a>
        </section>
    </c:param>
</c:import>
