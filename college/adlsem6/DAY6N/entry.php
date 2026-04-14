<!DOCTYPE html>
<html>
<head>
    <title>Product Display</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="p-5 bg-primary text-white text-center">
    <h1>Product Display</h1>
</div>

<div class="container mt-5">

    <div class="row mb-4">
        <div class="col-md-12 text-center">
            <a href="index.php" class="btn btn-success">Enter Product Details</a>
        </div>
    </div>

    <form method="POST" action="entry_product.php">

        <div class="row mb-3">
            <div class="col-md-12">
                <label class="form-label">Product Type</label>
                <select name="type" class="form-control" required>
                    <option value="">Please Select Product Type</option>
                    <option value="computer">Computer</option>
                    <option value="mobile">Mobile</option>
                </select>
            </div>
        </div>

        <div class="row mb-3">
            <div class="col-md-12">
                <label class="form-label">Product Name</label>
                <input type="text" name="name" class="form-control" required>
            </div>
        </div>

        <div class="row mb-3">
            <div class="col-md-12">
                <label class="form-label">Product Colour</label>
                <input type="text" name="color" class="form-control" required>
            </div>
        </div>

        <div class="row mb-4">
            <div class="col-md-12">
                <label class="form-label">Product Material</label>
                <input type="text" name="material" class="form-control" required>
            </div>
        </div>

        <div class="row">
            <div class="col-md-12">
                <button type="submit" class="btn btn-primary w-100">
                    Submit Product
                </button>
            </div>
        </div>

    </form>

</div>

</body>
</html>