
<%@ page import="java.util.List" %>
<%@ page import="com.taskmanagement.entity.TaskEntity" %>

<html>
<head>
    <title>Home</title>
    <style>
        table {
            border-collapse: collapse;
            width: 60%;
            margin-top: 20px;
        }
        th, td {
            border: 1px solid black;
            padding: 10px;
            text-align: center;
        }
        th {
            background-color: #f2f2f2;
        }
    </style>
</head>
<body>
    <h1>Welcome! ${user}</h1>
    <h1>Welcome To Task Manager</h1>
	<h3>${msg}</h3>
	<%
	    List<TaskEntity> tasks = (List<TaskEntity>) request.getAttribute("tasks");
		int count=1;
	%>
	
	<a href="/addTask">Add Task</a>
    <table>
        <tr>
            <th>Task ID</th>
            <th>Task Name</th>
            <th>Task Duration</th>
        </tr>

        <!-- Sample Data -->
		<%
			for(TaskEntity task: tasks){
		%>
	        <tr>
	            <td><%= count++ %></td>
	            <td><%= task.getName() %></td>
	            <td><%= task.getDuration() %></td>
	        </tr>
		<%
			}
		%>
    </table>

</body>
</html>