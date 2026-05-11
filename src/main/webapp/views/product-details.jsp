<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>${product.item} &middot; Dahab-Tech</title>
</head>
<body bgcolor="#f3f4f6">

<header>
    <table width="100%" border="0" cellpadding="16" cellspacing="0" bgcolor="#111827">
        <tr>
            <td>
                &nbsp;&nbsp;<font color="#fbbf24" size="6"><b>&#9670; Dahab-Tech</b></font>
                &nbsp;&nbsp;<font color="#9ca3af" size="2"><i>Premium tech, curated for you</i></font>
            </td>
            <td align="right">
                <font color="#e5e7eb">
                    Hello, <b><font color="#ffffff"><c:out value="${user}"/></font></b>
                    <c:if test="${role eq 'ADMIN'}">
                        &nbsp;<font color="#fbbf24"><b>&#9733; ADMIN</b></font>
                    </c:if>
                </font>
                &nbsp;&nbsp;|&nbsp;&nbsp;
                <a href="${pageContext.request.contextPath}/home">
                    <font color="#fbbf24">Catalog</font>
                </a>
                &nbsp;&nbsp;|&nbsp;&nbsp;
                <a href="${pageContext.request.contextPath}/logout">
                    <font color="#fbbf24">Sign out</font>
                </a>
                &nbsp;&nbsp;
            </td>
        </tr>
    </table>
</header>

<main>
    <table width="92%" align="center" border="0" cellpadding="0" cellspacing="0">

        <tr><td height="20"></td></tr>
        <tr>
            <td>
                <nav>
                    <font color="#6b7280" size="2">
                        <a href="${pageContext.request.contextPath}/home">Catalog</a>
                        &nbsp;&rarr;&nbsp;
                        <b><c:out value="${product.item}"/></b>
                    </font>
                </nav>
            </td>
        </tr>

        <tr><td height="15"></td></tr>

        <tr>
            <td bgcolor="#ffffff">
                <table width="100%" border="0" cellpadding="0" cellspacing="0">
                    <tr bgcolor="#fef3c7">
                        <td>
                            <table width="100%" border="0" cellpadding="22" cellspacing="0">
                                <tr>
                                    <td>
                                        <font color="#92400e" size="2"><b>PRODUCT &middot; #<c:out value="${product.id}"/></b></font>
                                        <h1><c:out value="${product.item}"/></h1>
                                    </td>
                                    <td align="right" valign="middle" width="220">
                                        <font color="#15803d" size="7">
                                            <b>$<c:out value="${product.price}"/></b>
                                        </font>
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>

                    <tr>
                        <td>
                            <table width="100%" border="0" cellpadding="22" cellspacing="0">
                                <tr>
                                    <td>
                                        <h3>&#9670; Product information</h3>
                                        <table width="100%" border="0" cellpadding="10" cellspacing="0">
                                            <tr bgcolor="#f9fafb">
                                                <td width="170"><b>Product ID</b></td>
                                                <td>#<c:out value="${product.id}"/></td>
                                            </tr>
                                            <tr>
                                                <td width="170"><b>Name</b></td>
                                                <td><c:out value="${product.item}"/></td>
                                            </tr>
                                            <tr bgcolor="#f9fafb">
                                                <td width="170"><b>Price</b></td>
                                                <td>
                                                    <font color="#15803d">
                                                        <b>$<c:out value="${product.price}"/></b>
                                                    </font>
                                                </td>
                                            </tr>
                                            <tr valign="top">
                                                <td width="170"><b>Description</b></td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${empty product.description}">
                                                            <font color="#9ca3af"><i>No description provided.</i></font>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <c:out value="${product.description}"/>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                            </tr>
                                        </table>

                                        <c:if test="${role eq 'ADMIN'}">
                                            <hr/>
                                            <fieldset>
                                                <legend>&nbsp;<b>&#9733; Admin actions</b>&nbsp;</legend>
                                                <p>
                                                    <font color="#6b7280" size="2">
                                                        Removing this product also deletes
                                                        <b><c:out value="${fn:length(reviews)}"/></b>
                                                        review<c:if test="${fn:length(reviews) ne 1}">s</c:if>
                                                        attached to it.
                                                    </font>
                                                </p>
                                                <form method="post"
                                                      action="${pageContext.request.contextPath}/delete-product">
                                                    <input type="hidden" name="id" value="${product.id}"/>
                                                    <button type="submit">
                                                        <b>Remove product from catalog</b>
                                                    </button>
                                                </form>
                                            </fieldset>
                                        </c:if>
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>

        <tr><td height="20"></td></tr>

        <tr>
            <td bgcolor="#ffffff">
                <table width="100%" border="0" cellpadding="22" cellspacing="0">
                    <tr>
                        <td>
                            <table width="100%" border="0" cellpadding="0" cellspacing="0">
                                <tr>
                                    <td>
                                        <h2>
                                            &#9733; Customer reviews
                                            <font color="#6b7280" size="3">
                                                (<c:out value="${fn:length(reviews)}"/>)
                                            </font>
                                        </h2>
                                    </td>
                                    <td align="right">
                                        <font color="#6b7280" size="2">
                                            Reviews shown newest first
                                        </font>
                                    </td>
                                </tr>
                            </table>

                            <hr/>

                            <c:choose>
                                <c:when test="${empty reviews}">
                                    <table width="100%" bgcolor="#f9fafb" cellpadding="30" cellspacing="0" border="0">
                                        <tr>
                                            <td align="center">
                                                <font color="#6b7280" size="3">
                                                    <i>Nobody has reviewed
                                                        <b><c:out value="${product.item}"/></b> yet.</i>
                                                </font>
                                                <br/><br/>
                                                <font color="#6b7280" size="2">
                                                    Be the first to share your thoughts
                                                    &mdash; your feedback helps other customers decide.
                                                </font>
                                            </td>
                                        </tr>
                                    </table>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="r" items="${reviews}" varStatus="rs">
                                        <table width="100%" border="0" cellpadding="0" cellspacing="0">
                                            <tr>
                                                <td bgcolor="${r.username eq user ? '#eff6ff' : '#f9fafb'}">
                                                    <table width="100%" border="0" cellpadding="14" cellspacing="0">
                                                        <tr>
                                                            <td>
                                                                <article>
                                                                    <header>
                                                                        <font color="#92400e">
                                                                            <b>&#9733;</b>
                                                                        </font>
                                                                        &nbsp;
                                                                        <b><c:out value="${r.username}"/></b>
                                                                        <c:if test="${r.username eq user}">
                                                                            &nbsp;
                                                                            <font color="#1d4ed8" size="2">
                                                                                <b>(your review)</b>
                                                                            </font>
                                                                        </c:if>
                                                                        &nbsp;&middot;&nbsp;
                                                                        <small>
                                                                            <font color="#6b7280">
                                                                                <c:out value="${r.createdAt}"/>
                                                                            </font>
                                                                        </small>
                                                                    </header>
                                                                    <blockquote>
                                                                        <c:out value="${r.comment}"/>
                                                                    </blockquote>
                                                                    <c:if test="${r.username eq user}">
                                                                        <form method="post"
                                                                              action="${pageContext.request.contextPath}/delete-review">
                                                                            <input type="hidden" name="id" value="${r.id}"/>
                                                                            <button type="submit">
                                                                                <b>Delete my review</b>
                                                                            </button>
                                                                            <small>
                                                                                <font color="#6b7280">
                                                                                    Only you can remove your own reviews.
                                                                                </font>
                                                                            </small>
                                                                        </form>
                                                                    </c:if>
                                                                </article>
                                                            </td>
                                                        </tr>
                                                    </table>
                                                </td>
                                            </tr>
                                        </table>
                                        <c:if test="${not rs.last}">
                                            <table width="100%"><tr><td height="10"></td></tr></table>
                                        </c:if>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>

        <tr><td height="20"></td></tr>

        <tr>
            <td bgcolor="#ffffff">
                <table width="100%" border="0" cellpadding="22" cellspacing="0">
                    <tr>
                        <td>
                            <h2>&#10010; Share your experience</h2>
                            <p>
                                <font color="#6b7280">
                                    Tell other customers what you think about
                                    <b><c:out value="${product.item}"/></b>. Honest reviews help everyone
                                    pick the right product.
                                </font>
                            </p>

                            <fieldset>
                                <legend>&nbsp;<b>Write a review</b>&nbsp;</legend>
                                <form method="post"
                                      action="${pageContext.request.contextPath}/add-review">
                                    <input type="hidden" name="productId" value="${product.id}"/>
                                    <p>
                                        <label for="comment">
                                            <b>Your thoughts</b>
                                            <font color="#6b7280" size="2">
                                                &nbsp;(2 to 500 characters)
                                            </font>
                                        </label>
                                    </p>
                                    <p>
                                        <textarea id="comment" name="comment"
                                                  rows="5" cols="80"
                                                  required minlength="2" maxlength="500"
                                                  placeholder="What did you like? What could be better? Would you recommend it?"></textarea>
                                    </p>
                                    <p>
                                        <button type="submit"><b>Post my review</b></button>
                                        &nbsp;
                                        <small>
                                            <font color="#6b7280">
                                                Posting as <b><c:out value="${user}"/></b>
                                            </font>
                                        </small>
                                    </p>
                                </form>
                            </fieldset>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>

        <tr><td height="40"></td></tr>
    </table>
</main>

<footer>
    <table width="100%" border="0" cellpadding="14" cellspacing="0" bgcolor="#111827">
        <tr>
            <td align="center">
                <font color="#9ca3af" size="2">
                    &copy; 2026 <b><font color="#fbbf24">Dahab-Tech</font></b>
                    &middot; Built with Java Servlets, MySQL &amp; Redis
                    &middot; Backend-focused demo
                </font>
            </td>
        </tr>
    </table>
</footer>

</body>
</html>
