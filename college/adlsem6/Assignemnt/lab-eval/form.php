<!DOCTYPE html>
<html>
<head>
    <title>Form</title>

    <script>
        function validateForm() {
            let text = document.forms["myForm"]["text"].value;
            let font = document.forms["myForm"]["font"].value;
            let size = document.forms["myForm"]["size"].value;

            if (text == "" || font == "" || size == "") {
                alert("All fields must be filled!");
                return false;
            }
            return true;
        }
    </script>
</head>

<body>

<form name="myForm" action="db.php" method="POST" onsubmit="return validateForm()">

    Enter Text:
    <input type="text" name="text"><br><br>

    Select Font:
    <select name="font">
        <option value="">--Select--</option>
        <option value="Arial">Arial</option>
        <option value="Courier">Courier</option>
        <option value="Times New Roman">Times New Roman</option>
    </select><br><br>

    Select Font Size:
    <select name="size">
        <option value="">--Select--</option>
        <option value="12px">12</option>
        <option value="16px">16</option>
        <option value="20px">20</option>
    </select><br><br>

    <button type="submit">Submit</button>

</form>

</body>
</html>