<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Spring MVC Demo Home Page</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            margin: 0;
            padding: 0;
        }
        header {
            background-color: #4CAF50;
            color: white;
            padding: 1em;
            text-align: center;
        }
        nav {
            background-color: #333;
            overflow: hidden;
            padding: 0;
        }
        nav a {
            float: left;
            display: block;
            color: white;
            text-align: center;
            padding: 14px 20px;
            text-decoration: none;
            font-size: 17px;
            line-height: 20px;
        }
        nav a:hover {
            background-color: #575757;
        }
        .container {
            padding: 2em;
        }
        h1 {
            color: #333;
        }
        footer {
            background-color: #333;
            color: white;
            text-align: center;
            padding: 1em;
            position: fixed;
            bottom: 0;
            width: 100%;
        }
    </style>
</head>
<body>
    <header>
        <h1>Welcome to the Spring MVC Demo</h1>
    </header>
    <nav>
        <a href="index.jsp">Home</a>
        <a href="/about">About</a>
        <a href="/contact">Contact</a>
        <a href="login.jsp">Login</a>
    </nav>
    <div class="container">
        <h2>Home Page</h2>
        <p>This is a demo application using Spring MVC. Below are some example links:</p>
    </div>
    <footer>
        &copy; 2024 Spring MVC Demo
    </footer>
</body>
</html>
