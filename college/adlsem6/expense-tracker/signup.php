<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Sign Up - ExpenseTracker</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body, html { height: 100%; }
    .auth-card { max-width: 480px; margin: auto; }
    .card { margin-top: 6vh; }
  </style>
</head>
<body class="bg-light">
  <main class="container auth-card">
    <div class="card shadow-sm">
      <div class="card-body">
        <h4 class="card-title mb-3">Create an account</h4>
        <p class="text-muted small">Enter details to sign up.</p>

        <div id="alertPlaceholder"></div>

        <form id="signupForm" action="auth.php" method="POST" novalidate>
          <input type="hidden" name="action" value="signup">
          
          <div class="mb-3">
            <label for="username" class="form-label">Username</label>
            <input type="text" class="form-control" id="username" name="username" placeholder="Choose a username" required>
          </div>
          <div class="mb-3">
            <label for="password" class="form-label">Password</label>
            <input type="password" class="form-control" id="password" name="password" placeholder="Enter password" required>
          </div>
          <div class="mb-3">
            <label for="confirmPassword" class="form-label">Confirm Password</label>
            <input type="password" class="form-control" id="confirmPassword" placeholder="Confirm password" required>
          </div>
          
          <div class="d-grid">
            <button type="submit" id="signupBtn" class="btn btn-primary">Sign Up</button>
          </div>
        </form>

        <div class="mt-3 text-center small text-muted">
          Already have an account? <a href="index.php">Sign in</a>
        </div>
      </div>
    </div>
  </main>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
  <script>
    const form = document.getElementById('signupForm');
    const alertPlaceholder = document.getElementById('alertPlaceholder');

    function showAlert(message, type = 'danger') {
      alertPlaceholder.innerHTML = `
        <div class="alert alert-${type} alert-dismissible" role="alert">
          ${message}
          <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>`;
    }

    form.addEventListener('submit', (e) => {
      const username = document.getElementById('username').value.trim();
      const password = document.getElementById('password').value;
      const confirmPassword = document.getElementById('confirmPassword').value;

      if (!username || !password || !confirmPassword) {
        e.preventDefault();
        showAlert('Please fill out all fields.', 'warning');
        return;
      }

      if (password !== confirmPassword) {
        e.preventDefault();
        showAlert('Passwords do not match.', 'warning');
        return;
      }

    });
  </script>
</body>
</html>