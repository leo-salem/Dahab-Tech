<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>Sign In &middot; Dahab-Tech</title>
</head>
<body bgcolor="#0b1220">

<header>
    <table width="100%" border="0" cellpadding="16" cellspacing="0" bgcolor="#111827">
        <tr>
            <td>
                &nbsp;&nbsp;<font color="#fbbf24" size="6"><b>&#9670; Dahab-Tech</b></font>
                &nbsp;&nbsp;<font color="#9ca3af" size="2"><i>Premium tech, curated for you</i></font>
            </td>
            <td align="right">
                <font color="#9ca3af" size="2">Don't have an account?</font>
                &nbsp;
                <a href="${pageContext.request.contextPath}/register">
                    <font color="#fbbf24"><b>Create one &rarr;</b></font>
                </a>
                &nbsp;&nbsp;
            </td>
        </tr>
    </table>
</header>

<main>
    <table width="100%" border="0" cellpadding="0" cellspacing="0">
        <tr><td height="50"></td></tr>
        <tr>
            <td align="center">
                <table width="520" border="0" cellpadding="0" cellspacing="0" bgcolor="#ffffff">
                    <tr bgcolor="#fef3c7">
                        <td>
                            <table width="100%" border="0" cellpadding="20" cellspacing="0">
                                <tr>
                                    <td>
                                        <font color="#92400e" size="2"><b>WELCOME BACK</b></font>
                                        <h1>Sign in to your account</h1>
                                        <p>
                                            <font color="#6b7280">
                                                Access your reviews, manage your profile,
                                                and keep exploring the Dahab-Tech catalog.
                                            </font>
                                        </p>
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>

                    <tr>
                        <td>
                            <table width="100%" border="0" cellpadding="25" cellspacing="0">
                                <tr>
                                    <td>
                                        <c:if test="${not empty errorMessage}">
                                            <table width="100%" bgcolor="#fee2e2" cellpadding="10"
                                                   cellspacing="0" border="0">
                                                <tr>
                                                    <td>
                                                        <font color="#991b1b">
                                                            <b>&#9888; <c:out value="${errorMessage}"/></b>
                                                        </font>
                                                    </td>
                                                </tr>
                                            </table>
                                            <br/>
                                        </c:if>

                                        <c:if test="${not empty successMessage}">
                                            <table width="100%" bgcolor="#dcfce7" cellpadding="10"
                                                   cellspacing="0" border="0">
                                                <tr>
                                                    <td>
                                                        <font color="#166534">
                                                            <b>&#10004; <c:out value="${successMessage}"/></b>
                                                        </font>
                                                    </td>
                                                </tr>
                                            </table>
                                            <br/>
                                        </c:if>

                                        <form method="post" action="${pageContext.request.contextPath}/login">
                                            <fieldset>
                                                <legend>&nbsp;<b>Account credentials</b>&nbsp;</legend>
                                                <table border="0" cellpadding="8" cellspacing="0" width="100%">
                                                    <tr>
                                                        <td width="120">
                                                            <label for="username"><b>Username</b></label>
                                                        </td>
                                                        <td>
                                                            <input type="text" id="username" name="username"
                                                                   size="35" required minlength="3" maxlength="50"
                                                                   pattern="[A-Za-z0-9_]+" autofocus/>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td><label for="password"><b>Password</b></label></td>
                                                        <td>
                                                            <input type="password" id="password" name="password"
                                                                   size="35" required minlength="4" maxlength="100"/>
                                                        </td>
                                                    </tr>
                                                </table>
                                            </fieldset>

                                            <p align="right">
                                                <button type="submit"><b>Sign in to Dahab-Tech &rarr;</b></button>
                                            </p>
                                        </form>

                                        <hr/>

                                        <p>
                                            <font color="#6b7280" size="2">
                                                New here?
                                            </font>
                                            <a href="${pageContext.request.contextPath}/register">
                                                <b>Create your free account</b>
                                            </a>
                                        </p>
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
        <tr><td height="40"></td></tr>
    </table>
</main>

<footer>
    <p align="center">
        <font color="#6b7280" size="2">
            &copy; 2026 Dahab-Tech &middot; Built with Java Servlets, MySQL &amp; Redis
        </font>
    </p>
</footer>

</body>
</html>
