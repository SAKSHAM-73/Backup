<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Studetn Portal</title>
</head>
<body>
    <h1>Welcome to student Portal</h1>
    <div>
        <h3> Enter new student</h3>
        <form action="enter.php" method="GET">
            <button type="submit">
                New student
            </button>
        </form>
    </div>
    <div>
        <h3> View and Modify student</h3>
        <form action="display.php" method="GET">
            <button type="submit">
                Student
            </button>
        </form>
    </div>
    <div>
        <h3> Past Students</h3>
        <form action="displaypast.php" method="GET">
            <button type="submit">
                Past
            </button>
        </form>
    </div>
</body>
</html>