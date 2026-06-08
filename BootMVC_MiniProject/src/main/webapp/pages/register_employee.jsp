<%@ page isELIgnored="false" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>

<link rel="stylesheet" href="<c:url value='/css/home.css' />">

<h1 style="color:red;text-align:center";>Register Employee</h1>


<frm:form modelAttribute="emp">
<table align="center">
<tr>
<td> Employee Name::</td>
<td><frm:input path="ename"/> </td>
</tr>

<tr>
<td> Employee Desg::</td>
<td><frm:input path="job"/> </td>
</tr>

<tr>
<td> Employee salary::</td>
<td><frm:input path="salary"/> </td>
</tr>

<tr>
<td> dept no </td>
<td><frm:input path="deptno"/> </td>
</tr>

<tr>
<td> <input type="submit" value="submit"></td>
<td> <input type="reset" value="cancel"> </td>
</tr>
</table>
</frm:form>


<br>
<br>
<center>
<a href="emp_add"><img src="images/add1.png" width="40px" height="50px"> Add Employee</a>&nbsp;&nbsp;&nbsp;&nbsp;
<a href="emp_data"><img src="images/edit.png" width="40px" height="50px"> edit Employee</a>&nbsp;&nbsp;&nbsp;&nbsp;

    <a href="./"><img src="images/home1.png" width="40px" height="50px">Home</a>
</center>

