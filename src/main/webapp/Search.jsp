<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">
     <div class="search-container mb-4">
        <input type="text" placeholder="Search by Username or Email..." 
               name="search" id="search" 
               class="form-control" style="max-width: 400px;">
    </div>

<h1 class="mb-4">Registered Users</h1>
<c:if test="${not empty actions}">
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Address</th>
                <th>Gender</th>
                <th>Course</th>
                <th>Age</th>
                <th>Image</th>
                <th>Actions</th>
            </tr>
        </thead>
        
     
        <tbody id="th-body">
            <c:forEach items="${actions}" var="data">
                <tr>
                    <td>${data.id}</td>
                    <td>${data.name}</td>
                    <td>${data.adress}</td>
                    <td>${data.gender}</td>
                    <td>${data.course}</td>
                    <td>${data.age}</td>
                    <td>
                        <img src="${pageContext.request.contextPath}/${data.imagePath}"  
                             alt="${data.name}" 
                             width="100" height="100" 
                             style="object-fit: cover; border-radius: 10px;">
                    </td>
                    <td>
                        <a href="DisplayController?id=${data.id}&actions=edit" class="btn btn-primary">Edit</a>
                        <a href="DisplayController?id=${data.id}&actions=delete" class="btn btn-danger" onclick="return askForDelete()">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</c:if>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>
    function askForDelete() {
        return confirm("Do you want to delete or not?");
    }

  
    $('#search').on('keyup', function() {
        const name = $(this).val().trim();
        search(name);
    });

    function search(name) {
        $.ajax({
            type: 'GET',
            url: 'Search',
            data: { name: name },
            dataType: 'json',
            success: function(response) {
                $('#th-body').empty(); 
                $.each(response, function(index, user) {
                    var row = '<tr>' +
                        '<td>' + user.id + '</td>' +
                        '<td>' + user.name + '</td>' +
                        '<td>' + user.adress + '</td>' +
                        '<td>' + user.gender + '</td>' +
                        '<td>' + user.course + '</td>' +
                        '<td>' + user.age + '</td>' +
                        '<td><img src="' + user.imagePath + '" alt="' + user.name + 
                        '" width="100" height="100" style="object-fit:cover; border-radius:10px;"></td>' +
                        '<td>' +
                        '<a class="btn btn-danger" href="DisplayController?id=' + user.id + '&actions=delete" onclick="return confirm(\'Are you sure?\')">Delete</a> ' +
                        '<a class="btn btn-primary" href="DisplayController?id=' + user.id + '&actions=edit">Edit</a>' +
                        '</td>' +
                        '</tr>';
                    $('#th-body').append(row);
                });
            },
            error: function(xhr, status, error) {
                console.log("Error:", error);
            }
        });
    }
</script>
</body>
</html>
