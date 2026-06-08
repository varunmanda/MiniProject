<%@ page isELIgnored="false"%>
<link rel="stylesheet" href="<c:url value='/css/update.css' />">
<%@taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>

<%-- <link rel="stylesheet" href="<c:url value='/css/update.css' />"> --%>

<h1 style="color: red;text-align: center;">Update Employee</h1>
<frm:form modelAttribute="emp">
<table align="center">
<tr>
<td>Employee Number::</td>
<td><frm:input path="empno" readonly="true"/></td>
</tr>

<tr>
<td>Employee Name::</td>
<td><frm:input path="ename"/></td>
</tr>

<tr>
<td>Employee job::</td>
<td><frm:input path="job"/></td>
</tr>

<tr>
<td>Employee salary::</td>
<td><frm:input path="salary"/></td>
</tr>

<tr>
<td>Deptno::</td>
<td><frm:input path="deptno"/></td>
</tr>

<tr>
<td><input type="submit" value="updateEmployee"></td>
<td><input type="reset" value="cancel"></td>
</tr>

</table>
</frm:form>

