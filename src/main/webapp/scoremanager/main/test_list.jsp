<%-- 成績一覧JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:import url="/common/base.jsp" >
	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="scripts"></c:param>

	<c:param name="content">
		<section class="me=4">
			<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">成績管理</h2>
			<form method="get">
				<div class="row border mx-3 mb-3 py-2 align-items-center rounded" id="filter">
					<div class="col-md-2">
						<label class="form-label" for="test-f1-select">入学年度</label>
						<select class="form-select" id="test-f1-select" name="f1">
							<option value="0">--------</option>
							<c:forEach var="year" items="${ent_year_set }">
								<%-- 現在のyearと選択されていたf1が一致していた場合selectedを追記 --%>
								<option value="${year }" <c:if test="${year==f1 }">selected</c:if>>${year }</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-2">
						<label class="form-label" for="test-f2-select">クラス</label>
						<select class="form-select" id="test-f2-select" name="f2">
							<option value="0">--------</option>
							<c:forEach var="num" items="${class_num}">
								<%-- 現在のnumと選択されていたf2が一致していた場合selectedを追記 --%>
								<option value="${num }" <c:if test="${num==f2 }">selected</c:if>>${num }</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-4">
						<label class="form-label" for="test-f3-select">科目</label>
						<select class="form-select" id="test-f3-select" name="f3">
							<option value="0">--------</option>
							<c:forEach var="subject" items="${subjects }">
								<%-- 現在のnumと選択されていたf3が一致していた場合selectedを追記 --%>
								<option value="${subject.cd }" <c:if test="${subject.cd==f3 }">selected</c:if>>${subject.name}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-2">
						<label class="form-label" for="test-f4-select">回数</label>
						<select class="form-select form-select-sm" id="test-f4-select" name="f4">
							<option value="0">--------</option>
							<c:forEach var="time" items="${time}">
								<%-- 現在のnumと選択されていたf4が一致していた場合selectedを追記 --%>
								<option value="${time }" <c:if test="${time==f4 }">selected</c:if>>${time }</option>
							</c:forEach>
						</select>
					</div>	
					
					<div class="col-md-2">
						<button class="btn btn-secondary" id="filter-button">検索</button>
					</div>
					<div class="mt-2 text-warning">${errors.get("f1") }</div>
				</div>
			</form>

            <c:if test="${not empty list}">
			    <div>検索結果:${list.size()} 回</div>
			
			    <form method="post" action="TestRegist.action">
			        <table class="table table-hover">
			            <tr>
			                <th>入学年度</th>
			                <th>クラス</th>
			                <th>学生番号</th>
			                <th>氏名</th>
			                <th>点数</th>
			            </tr>
			
			            <c:forEach var="test" items="${list}">
			                <tr>
			                    <td>${test.entYear}</td>
			                    <td>${test.classNum}</td>
			                    <td>${test.no}</td>
			                    <td>${test.name}</td>
			
			                    <td>
			                        <input type="number" name="point" value="${test.point}"
			                               class="form-control" min="0" max="100">
			
			                        <input type="hidden" name="student_no" value="${test.no}">
			
			                        <c:if test="${not empty errors[test.no]}">
			                            <div class="text-danger small">${errors[test.no]}</div>
			                        </c:if>
			                    </td>
			                </tr>
			            </c:forEach>
			        </table>
			
			        <input type="hidden" name="count" value="${empty f4 ? 0 : f4}">
			        <input type="hidden" name="subject" value="${f3}">
			
			        <div class="col-2 text-center">
			            <button type = "submit" class="btn btn-secondary" id="create-button" name="end">
			                登録して終了
			            </button>
			        </div>
			    </form>
			</c:if>
	
		</section>
	</c:param>
</c:import>