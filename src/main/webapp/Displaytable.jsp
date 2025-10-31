<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

</head>
<body>
<h1>User Details</h1>

<input type="text" id="search" name="search">

<c:if test="${not empty action}">

<table>
  <thead>
    <tr>
    <th>Id</th>
    <th>Name</th>
    <th>Age</th>
    <th>Address</th>
    <th>Gender</th>
    <th>Course</th>
    <th>Image</th>
    <th>Action</th>  
      </tr>
  </thead>
 
<tbody id="th-body">
  <c:forEach items = "${action}" var= "data">
  <tr>
  <td>${data.id}</td>
  <td>${data.name}</td>
  <td>${data.age}</td>
  <td>${data.address}</td>
  <td>${data.gender}</td>
  <td>${data.course}</td>
  <td><img src="${pageContext.request.contextPath}/Images/${data.file_path}" width="120" height="100" alt="Image"></td>
 <td> <a href="DeleteUpdatecontoller?id=${data.id}&action=delete" onclick="return Deleteconformation() ">Delete</a> </td>
 <td> <a href="DeleteUpdatecontoller?id=${data.id}&action=update">Edit </a></td>
  </tr>
  </c:forEach>
  </tbody>
</table>
</c:if>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
	<script>
	function Deleteconformation() {
		return confirm("Are you sure you want to delete");
	}
	   $('#search').on('keyup', function() {
	        const name = $(this).val().trim();
	        search(name);
	    });
	   function search(name) {
	        $.ajax({
	            type: 'GET',
	            url: 'SearchController',
	            data: { name: name },
	            dataType: 'json',
	            success: function(response) {
	                $('#th-body').empty(); 
	                $.each(response, function(index, user) {
	                    var row = '<tr>' +
	                        '<td>' + user.id + '</td>' +
	                        '<td>' + user.name + '</td>' +
	                        '<td>' + user.age + '</td>' +
	                        '<td>' + user.address + '</td>' +
	                        '<td>' + user.gender + '</td>' +
	                        '<td>' + user.course + '</td>' +
	                        '<td><img src="${pageContext.request.contextPath}/Images/' + user.File_path + '" alt="' + user.name + 
	                        '" width="100" height="100" style="object-fit:cover; border-radius:10px;"></td>' +
	                        '<td>' +
	                        '<a href="DeleteUpdatecontoller?id=' + user.id + '&action=delete" onclick="return confirm(\'Are you sure?\')">Delete</a> ' +
	                        '<a href="DeleteUpdatecontoller?id=' + user.id + '&action=edit">Edit</a>' +
	                        '</td>';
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