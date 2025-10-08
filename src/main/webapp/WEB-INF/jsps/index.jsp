<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
 <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html lang="en">
<head>
<!-- Required meta tags -->
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- Bootstrap CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">

<title>Hello, world!</title>
</head>
<body>
	<div class="container">
	<h1 class="pb-3 pt=3">Reports application</h1>
<div>
	<form:form action="search" modelAttribute="search" method="POST">
		<table>
			<tr>
				<td>Plan Name:</td>
				<td> 
				<form:select path="planName">
						<form:option value="">-Select-</form:option>
						<form:options items="${names}"/>
					</form:select>
					
				</td>

				<td>Plan Status:</td>
				<td>
				<form:select path="planStatus">
						<form:option value="">-Select-</form:option>
						<form:options items="${status}"/>
					</form:select>
					</td>
					
						<td>Gender:</td>
				<td>
				<form:select path="gender">
						<form:option value="">-Select-</form:option>
						<form:option value="Male">Male</form:option>
						<form:option value="Fe-Male">Fe-Male</form:option>
					</form:select>
					</td>


			</tr>
			<tr>
			<td>Start Date:</td>
			<td> <form:input path="startDate" type="date" data-date-format="mm/dd/yyyy"/></td>
			<td>End Date:</td>
			<td> <form:input path="endDate" type="date" data-date-format="mm/dd/yyyy"/></td>
			</tr>
			<tr>
			<td><a href="/"  class="btn  btn-danger">Reset</a></td>
			<td>
			<input type="submit" value="search" class="btn  btn-primary"/>
			</td>
			</tr>
		</table>


	</form:form> 
	<hr/>
	<table class="table table-striped table-hover">
	<thead>
	<tr>
	<th>S.no</th>
	<th>Holder Name</th>
	<th>Gender</th>
	<th>Plan Name </th>
	<th>Plan Status</th>
	<th>Start Date</th>
	<th>End Date</th>
		<th>Benefit Amount</th>
	
	
	</tr>
	
	</thead>
	<tbody>
	<c:forEach items="${plans}" var="plan" varStatus="index">
	<tr>
	<td>${index.count}</td>
	<td>${plan.citizenName}</td>
	<td>${plan.gender}</td>
	<td>${plan.planName}</td>
	<td>${plan.planStatus}</td>
	<td>${plan.planStartDate}</td>
	<td>${plan.planEndDate}</td>
	<td>${plan.benefitAmt}</td>
	</tr>
	
	</c:forEach>
	<tr>
	
	<c:if test="${empty plans}">
	<td class="text-danger" colspan="8" style="text-align:center">No Records Found.</td>
	</c:if>
	</tr>
	</tbody>
	
	</table>
	
	<hr/> 

	Export:<a href="excel">Excel</a> <a href="pdf">Pdf</a>
	</div>
	</div>

	<!-- Optional JavaScript; choose one of the two! --> 

	<!-- Option 1: Bootstrap Bundle with Popper -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
		crossorigin="anonymous"></script>

	<!-- Option 2: Separate Popper and Bootstrap JS -->
	<!--
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.9.2/dist/umd/popper.min.js" integrity="sha384-IQsoLXl5PILFhosVNubq5LC7Qb9DXgDA9i+tQ8Zj3iwWAwPtgFTxbJ8NT4GN1R8p" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.min.js" integrity="sha384-cVKIPhGWiC2Al4u+LWgxfKTRIcfu0JTxR+EQDz/bgldoEyl4H0zUF0QKbrJ0EcQF" crossorigin="anonymous"></script>
    -->
</body>
</html>