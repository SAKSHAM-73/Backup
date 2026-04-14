<?php
session_start();
?>

<!DOCTYPE html>
<html>
<head>
    <title>Student Login</title>
</head>

<body>

<h3>Login Student</h3>

<form action="validation.php" method="POST">
    
    <div>
        <label>Username (Email)</label>
        <input type="text" name="username" required>
    </div>

    <div>
        <label>Password (Roll No)</label>
        <input type="password" name="password" required>
    </div>

    <div>
        <button type="submit">Login</button>
    </div>

</form>

</body>
</html>