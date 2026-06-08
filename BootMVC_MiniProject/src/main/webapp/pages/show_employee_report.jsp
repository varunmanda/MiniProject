<%-- <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false"%>

<link rel="stylesheet" href="<c:url value='/css/home.css' />">

<c:choose>
<c:when test="${!empty empList}">
<h1 style="color:red;text-align:center"> Employees Report </h1>
<h2 style="color: green;text-align: center;">${resultMsg}</h2>
<table border="1" align="center" >
<tr style="color: red"><th>empno </th><th> emp name</th><th> Job </th> <th>salary </th><th> deptno</th> <th>operations</th></tr>
<c:forEach var="emp" items="${empList}">
<tr style="color: blue">
<td>${emp.empno }</td>
<td>${emp.ename}</td>
<td>${emp.job }</td>
<td>${emp.salary}</td> 
<td>${emp.deptno}</td>
<td><a href="emp_edit?no=${emp.empno}"><img src="images/edit.png" width="30" height="30"></a>
<a href="emp_delete?no=${emp.empno }" onclick="return confirm('Do You Want Delete Employee')"><img alt="not found" src="images/delete.png" width="30" height="30"></a></td>
</tr>

</c:forEach>
</table>
</c:when>
<c:otherwise>
<h1 style="color:red;text-align:center"> Employees Not found </h1>
</c:otherwise>

</c:choose> --%>
<br>
<br>
<center>
<a href="emp_add"><img src="images/add1.png" width="40px" height="50px"> Add Employee</a>&nbsp;&nbsp;&nbsp;&nbsp;
<a href="emp_data"><img src="images/edit.png" width="40px" height="50px"> edit Employee</a>&nbsp;&nbsp;&nbsp;&nbsp;
    <a href="./"><img src="images/home1.png" width="40px" height="50px">Home</a>
    
</center>
