<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý User - PolyOE</title>
    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 30px;
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            color: #333;
        }

        .container {
            max-width: 1100px;
            margin: 0 auto;
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
            overflow: hidden;
        }

        .header {
            padding: 18px 24px;
            background: #2c3e50;
            color: white;
        }

        .header h2 {
            margin: 0;
            font-size: 22px;
        }

        .content {
            padding: 24px;
        }

        .tab-header {
            display: flex;
            gap: 8px;
            margin-bottom: 20px;
            border-bottom: 1px solid #ddd;
        }

        .tab-btn {
            padding: 10px 18px;
            border: none;
            background: #e9ecef;
            color: #333;
            cursor: pointer;
            border-radius: 8px 8px 0 0;
            font-size: 14px;
            font-weight: bold;
        }

        .tab-btn.active {
            background: #ffffff;
            border: 1px solid #ddd;
            border-bottom: 1px solid #fff;
            margin-bottom: -1px;
        }

        .tab-content {
            display: none;
        }

        .tab-content.active {
            display: block;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            font-size: 14px;
        }

        th, td {
            padding: 10px 12px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #f1f3f5;
            font-weight: bold;
        }

        tr:hover {
            background: #fafafa;
        }

        a {
            color: #0d6efd;
            text-decoration: none;
            font-weight: bold;
        }

        a:hover {
            text-decoration: underline;
        }

        .form-group {
            margin-bottom: 14px;
        }

        .form-group label {
            display: block;
            margin-bottom: 6px;
            font-weight: bold;
            font-size: 14px;
        }

        .form-group input[type="text"],
        .form-group input[type="password"] {
            width: 100%;
            padding: 10px 12px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
            outline: none;
        }

        .form-group input[type="text"]:focus,
        .form-group input[type="password"]:focus {
            border-color: #0d6efd;
        }

        .radio-group {
            display: flex;
            gap: 20px;
            align-items: center;
            margin-top: 6px;
        }

        .btn-row {
            margin-top: 18px;
            display: flex;
            gap: 8px;
            flex-wrap: wrap;
        }

        button {
            padding: 9px 18px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
            color: white;
        }

        .btn-create {
            background: #28a745;
        }

        .btn-update {
            background: #0d6efd;
        }

        .btn-delete {
            background: #dc3545;
        }

        .btn-reset {
            background: #6c757d;
        }

        button:hover {
            opacity: 0.9;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="header">
        <h2>Quản lý User - PolyOE</h2>
    </div>

    <div class="content">
        <div class="tab-header">
            <button class="tab-btn active" onclick="showTab('danhsach', this)">DANH SÁCH</button>
            <button class="tab-btn" onclick="showTab('capnhat', this)">CẬP NHẬT</button>
        </div>

        
        <div id="danhsach" class="tab-content active">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>PASSWORD</th>
                        <th>FULLNAME</th>
                        <th>EMAIL</th>
                        <th>ROLE</th>
                        <th>ACTIVE?</th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="u" items="${items}">
                        <tr>
                            <td>${u.id}</td>
                            <td>${u.password}</td>
                            <td>${u.fullname}</td>
                            <td>${u.email}</td>
                            <td>${u.admin ? 'admin' : 'user'}</td>
                            <td>${u.admin ? 'yes' : 'no'}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/user/edit/${u.id}">Edit</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <div id="capnhat" class="tab-content">
            <form id="userForm" method="post">
                <div class="form-group">
                    <label>Username</label>
                    <input type="text" name="id" value="${form.id}" />
                </div>

                <div class="form-group">
                    <label>Password</label>
                    <input type="password" name="password" value="${form.password}" />
                </div>

                <div class="form-group">
                    <label>Fullname</label>
                    <input type="text" name="fullname" value="${form.fullname}" />
                </div>

                <div class="form-group">
                    <label>Email Address</label>
                    <input type="text" name="email" value="${form.email}" />
                </div>

                <div class="form-group">
                    <label>Role</label>
                    <div class="radio-group">
                        <label>
                            <input type="radio" name="admin" value="true"
                                   ${form != null && form.admin ? 'checked' : ''} />
                            Admin
                        </label>
                        <label>
                            <input type="radio" name="admin" value="false"
                                   ${form == null || !form.admin ? 'checked' : ''} />
                            User
                        </label>
                    </div>
                </div>

                <div class="btn-row">
                    <button type="button" class="btn-create" onclick="submitAction('create')">Create</button>
                    <button type="button" class="btn-update" onclick="submitAction('update')">Update</button>
                    <button type="button" class="btn-delete" onclick="submitAction('delete')">Delete</button>
                    <button type="button" class="btn-reset" onclick="resetForm()">Reset</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
    function showTab(tabName, btn) {
        document.querySelectorAll('.tab-content').forEach(t => t.classList.remove('active'));
        document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
        document.getElementById(tabName).classList.add('active');
        btn.classList.add('active');
    }

    function submitAction(action) {
        var form = document.getElementById('userForm');
        var ctx = '${pageContext.request.contextPath}';
        form.action = ctx + '/user/' + action;
        form.submit();
    }

    function resetForm() {
        document.getElementById('userForm').reset();
    }

    <c:if test="${form != null}">
        document.getElementById('danhsach').classList.remove('active');
        document.getElementById('capnhat').classList.add('active');
        document.querySelectorAll('.tab-btn')[0].classList.remove('active');
        document.querySelectorAll('.tab-btn')[1].classList.add('active');
    </c:if>
</script>

</body>
</html>