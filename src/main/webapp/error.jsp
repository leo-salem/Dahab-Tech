<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>Something went wrong &middot; Dahab-Tech</title>
</head>
<body bgcolor="#0b1220">

<header>
    <table width="100%" border="0" cellpadding="16" cellspacing="0" bgcolor="#111827">
        <tr>
            <td align="center">
                <font color="#fbbf24" size="6"><b>&#9670; Dahab-Tech</b></font>
            </td>
        </tr>
    </table>
</header>

<main>
    <table width="100%" border="0" cellpadding="0" cellspacing="0">
        <tr><td height="50"></td></tr>
        <tr>
            <td align="center">
                <table width="640" border="0" cellpadding="0" cellspacing="0" bgcolor="#ffffff">
                    <tr bgcolor="#fee2e2">
                        <td>
                            <table width="100%" border="0" cellpadding="22" cellspacing="0">
                                <tr>
                                    <td>
                                        <font color="#991b1b" size="2"><b>WE HIT A SNAG</b></font>
                                        <h1><font color="#991b1b">Something went wrong</font></h1>
                                        <p>
                                            <font color="#7f1d1d">
                                                The action could not be completed. Below is the
                                                reason &mdash; please try again, or head back to the catalog.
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
                                        <fieldset>
                                            <legend>&nbsp;<b>Details</b>&nbsp;</legend>
                                            <c:choose>
                                                <c:when test="${not empty errorMessage}">
                                                    <p>
                                                        <font color="#991b1b">
                                                            <b>&#9888; <c:out value="${errorMessage}"/></b>
                                                        </font>
                                                    </p>
                                                </c:when>
                                                <c:when test="${not empty pageContext.errorData.statusCode}">
                                                    <p>
                                                        Status code:
                                                        <b><c:out value="${pageContext.errorData.statusCode}"/></b>
                                                    </p>
                                                </c:when>
                                                <c:otherwise>
                                                    <p>An unexpected error occurred. Please try again later.</p>
                                                </c:otherwise>
                                            </c:choose>
                                        </fieldset>

                                        <hr/>

                                        <p>
                                            <a href="${pageContext.request.contextPath}/home">
                                                <b>&larr; Back to the catalog</b>
                                            </a>
                                            &nbsp;&nbsp;|&nbsp;&nbsp;
                                            <a href="${pageContext.request.contextPath}/login">Sign in again</a>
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
            &copy; 2026 <font color="#fbbf24"><b>Dahab-Tech</b></font>
            &middot; Built with Java Servlets, MySQL &amp; Redis
        </font>
    </p>
</footer>

</body>
</html>
