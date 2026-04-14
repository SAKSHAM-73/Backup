<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Enter Student</title>

    <script>
        function validateEmail() {
            const email = document.getElementById("email").value;
            const emailPattern = /^[^@\s]+@[^@\s]+\.[^@\s]+$/;

            if (!emailPattern.test(email)) {
                alert("Invalid email format");
                return false;
            } else {
                document.getElementById("emailError").innerText = "";
                return true;
            }
        }
    </script>
</head>

<body>
    <h3>Enter New Student</h3>

    <div>
        <form action="enterdb.php" method="POST" onsubmit="return validateEmail()">
            <div>
                <label>Name</label>
                <input type="text" name="Name" required>
            </div>

            <div>
                <label>Roll no</label>
                <input type="text" name="Roll-No" required>
            </div>

            <div>
                <label>Email</label>
                <input type="text" name="Email" id="email" required>
                <span id="emailError" style="color:red;"></span>
            </div>

            <div>
                <button type="submit">Submit</button>
            </div>
        </form>
    </div>

    <div>
        <form action="index.php" method="GET">
            <button type="submit">Home</button>
        </form>
    </div>
</body>
</html>
