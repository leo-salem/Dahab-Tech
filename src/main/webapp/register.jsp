<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>Create Account &middot; Dahab-Tech</title>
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
                <font color="#9ca3af" size="2">Already a member?</font>
                &nbsp;
                <a href="${pageContext.request.contextPath}/login">
                    <font color="#fbbf24"><b>Sign in &rarr;</b></font>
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
                <table width="560" border="0" cellpadding="0" cellspacing="0" bgcolor="#ffffff">
                    <tr bgcolor="#fef3c7">
                        <td>
                            <table width="100%" border="0" cellpadding="20" cellspacing="0">
                                <tr>
                                    <td>
                                        <font color="#92400e" size="2"><b>JOIN THE COMMUNITY</b></font>
                                        <h1>Create your Dahab-Tech account</h1>
                                        <p>
                                            <font color="#6b7280">
                                                Browse the catalog, share honest reviews, and help other
                                                customers pick the right gear.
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

                                        <form method="post" action="${pageContext.request.contextPath}/register">
                                            <fieldset>
                                                <legend>&nbsp;<b>Choose your credentials</b>&nbsp;</legend>
                                                <table border="0" cellpadding="8" cellspacing="0" width="100%">
                                                    <tr>
                                                        <td width="140" valign="top">
                                                            <label for="username"><b>Username</b></label>
                                                        </td>
                                                        <td>
                                                            <input type="text" id="username" name="username"
                                                                   size="35" required minlength="3" maxlength="50"
                                                                   pattern="[A-Za-z0-9_]+" autofocus/>
                                                            <br/>
                                                            <font color="#6b7280" size="2">
                                                                3 to 50 characters &middot; letters, digits or underscore only
                                                            </font>
                                                        </td>
                                                    </tr>
                                                    <tr>
                                                        <td valign="top">
                                                            <label for="password"><b>Password</b></label>
                                                        </td>
                                                        <td>
                                                            <input type="password" id="password" name="password"
                                                                   size="35" required minlength="4" maxlength="100"/>
                                                            <br/>
                                                            <font color="#6b7280" size="2">
                                                                Pick something memorable &middot; minimum 4 characters
                                                            </font>
                                                        </td>
                                                    </tr>
                                                </table>
                                            </fieldset>

                                            <p>
                                                <font color="#6b7280" size="2">
                                                    By creating an account you'll be able to post reviews
                                                    and manage your profile from any device.
                                                </font>
                                            </p>

                                            <p align="right">
                                                <button type="submit"><b>Create my account &rarr;</b></button>
                                            </p>
                                        </form>

                                        <hr/>

                                        <p>
                                            <font color="#6b7280" size="2">Already have an account?</font>
                                            &nbsp;
                                            <a href="${pageContext.request.contextPath}/login"><b>Sign in here</b></a>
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
