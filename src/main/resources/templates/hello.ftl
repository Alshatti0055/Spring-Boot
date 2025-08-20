<!DOCTYPE html>
<html>
<head>
<title>Library Books</title>
<link rel="stylesheet" href="/css/style.css">
</head>
<body>
<h1>Available Books</h1>
<table border="1">
    <tr>
        <th>Title</th>
        <th>Author</th>
        <th>Available</th>
    </tr>
    <#list books as book>
        <tr>
            <td>${book.title}</td>
            <td>${book.author}</td>
       // <td>${book.available string("Yes", "No")}</td> //
        </tr>
    </#list>
</table>

<h2>Add Book</h2>
<form action="/books/add" method="post">
    Title: <input type="text" name="title" required><br>
    Author: <input type="text" name="author" required><br>
    <input type="submit" value="Add Book">
</form>
</body>
</html>