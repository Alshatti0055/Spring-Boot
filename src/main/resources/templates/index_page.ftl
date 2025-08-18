<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>FreeMarker Beispiel</title>
</head>
<body>
    <div class="container">
        <h1 class="form-signin-heading">Baeldung: Keycloak &amp; Spring Boot</h1>
        <p>Welcome to a Thymeleaf UI served by Spring Boot and secured using Keycloak!</p>
        <#if !isAuthenticated>
            <a href="/oauth2/authorization/keycloak">
                <button type="button" class="btn btn-lg btn-primary btn-block">Login</button>
            </a>
        </#if>
        <#if isAuthenticated>
            <p>Hi <span>${name}..</span>!</p>
            <a href="/logout"><button type="button" class="btn btn-lg btn-primary">Logout</button></a>

            <#if isNice>
                <a href="/nice">
                    <button type="button" class="btn btn-lg btn-primary">Browse to NICE users page</button>
                </a>
            </#if>
        </#if>
    </div>
</body>
</html>
