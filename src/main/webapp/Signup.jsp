<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
      <%@ taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.4.1/dist/css/bootstrap.min.css" integrity="sha384-Vkoo8x4CGsO3+Hhxv8T/Q5PaXtkKtu6ug5TOeNV6gBiFeWPGFN9MuhOf23Q9Ifjh" crossorigin="anonymous">
</head>
<body>
<section class="vh-100" style="background-color: #eee;">
  <div class="container h-100">
    <div class="row d-flex justify-content-center align-items-center h-100">
      <div class="col-lg-12 col-xl-11">
        <div class="card text-black" style="border-radius: 25px;">
          <div class="card-body p-md-5">
            <div class="row justify-content-center">
              <div class="col-md-10 col-lg-6 col-xl-5 order-2 order-lg-1">

                <p class="text-center h1 fw-bold mb-5 mx-1 mx-md-4 mt-4">Sign up</p>

                <form class="mx-1 mx-md-4" action="Signup" method="POST" enctype="multipart/form-data">
				
				<input type="hidden" name="id" value="${action.id}">
				
                  <div class="d-flex flex-row align-items-center mb-4">
                    <i class="fas fa-user fa-lg me-3 fa-fw"></i>
                    <div data-mdb-input-init class="form-outline flex-fill mb-0">
                      <input type="text" id="form3Example1c" class="form-control" name="name" value="${action.name}"/>
                      <label class="form-label" for="form3Example1c">Your Name</label>
                    </div>
                  </div>

                  <div class="d-flex flex-row align-items-center mb-4">
                    <i class="fas fa-envelope fa-lg me-3 fa-fw"></i>
                    <div data-mdb-input-init class="form-outline flex-fill mb-0">
                      <input type="number" id="form3Example3c" class="form-control"  name="age" value="${action.age}"/>
                      <label class="form-label" for="form3Example3c">Your Age</label>
                    </div>
                  </div>

                  <div class="d-flex flex-row align-items-center mb-4">
                    <i class="fas fa-lock fa-lg me-3 fa-fw"></i>
                    <div data-mdb-input-init class="form-outline flex-fill mb-0">
                      <input type="text" id="form3Example4c" class="form-control"  name="address" value="${action.address}"/>
                      <label class="form-label" for="form3Example4c">Your Address</label>
                    </div>
                  </div>
<div class="from_group">
<label>Gender</label>
                 <div class="form-check">
  <input class="form-check-input" type="radio" name="gender" id="flexRadioDefault1" value="Male" <c:if test="${action.gender eq 'Male'}">checked</c:if>>
  <label class="form-check-label" for="flexRadioDefault1">
    Male
  </label>
</div>
<div class="form-check">
  <input class="form-check-input" type="radio" name="gender" id="flexRadioDefault2" value="Female" <c:if test="${action.gender eq 'Female'}">checked</c:if>>
  <label class="form-check-label" for="flexRadioDefault2">
    Female
  </label>
</div>
<div class="form-check">
  <input class="form-check-input" type="radio" name="gender" id="flexRadioDefault2" value="Other" <c:if test="${action.gender eq 'Other'}">checked</c:if>>
  <label class="form-check-label" for="flexRadioDefault2">
    Other
  </label>
</div>
</div>

                 <div class="form-group">
                    <label for="course">Course:</label>
                    <select class="form-control" id="course" name="course">
                      <option value="">Select Course</option>
                      <option value="Java" <c:if test="${action.course eq 'Java'}">selected</c:if>>Java</option>
                      <option value="Python" <c:if test="${action.course eq 'Python'}">selected</c:if>>Python</option>
                      <option value="Spring Boot" <c:if test="${action.course eq 'Spring Boot'}">selected</c:if>>Spring Boot</option>
                      <option value="Web Development" <c:if test="${action.course eq 'Web Development'}">selected</c:if>>Web Development</option>
                    </select>
                  </div>
                  
                  <div>
                  <label>Image</label>
                  <img src="${pageContext.request.contextPath}/Images/${action.file_path}" width="120" height="100" alt="Image">
                  </div>
                  
                  
                  <div class="form-group">
                  <label for="img">Image</label>
                  <input type="file" id="img" name="img">
                  </div>
                  
                  <div class="d-flex justify-content-center mx-4 mb-3 mb-lg-4">
                    <button  type="submit" data-mdb-button-init data-mdb-ripple-init class="btn btn-primary btn-lg">Register</button>
                  </div>

                </form>

              </div>
              <div class="col-md-10 col-lg-6 col-xl-7 d-flex align-items-center order-1 order-lg-2">

                <img src="https://mdbcdn.b-cdn.net/img/Photos/new-templates/bootstrap-registration/draw1.webp"
                  class="img-fluid" alt="Sample image">

              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</section>
</body>
</html>