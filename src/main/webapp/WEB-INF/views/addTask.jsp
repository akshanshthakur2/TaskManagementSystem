<html>
<head>
    <title>Add Task</title>
    <style>
        body {
            font-family: Arial;
            margin: 40px;
        }
        form {
            width: 300px;
        }
        input {
            width: 100%;
            padding: 8px;
            margin: 10px 0;
        }
        button {
            padding: 10px;
            width: 100%;
            background-color: green;
            color: white;
            border: none;
        }
    </style>
</head>
<body>
	<h3>${msg}</h3>
    <h2>Add New Task</h2>

    <form action="/saveTask" method="post">
        
        <label>Task Name:</label>
        <input type="text" name="name" required />

        <label>Task Duration:</label>
        <input type="text" name="duration" placeholder="e.g. 2 Hours" required />

        <button type="submit">Add Task</button>

    </form>

</body>
</html>