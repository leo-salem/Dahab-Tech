<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>Catalog &middot; Dahab-Tech</title>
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

        <tr><td height="25"></td></tr>
        <tr>
            <td bgcolor="#fef3c7">
                <table width="100%" border="0" cellpadding="22" cellspacing="0">
                    <tr>
                        <td>
                            <font color="#92400e" size="2"><b>YOUR DASHBOARD</b></font>
                            <h2>
                                Welcome back,
                                <font color="#b45309"><c:out value="${user}"/></font>!
                            </h2>
                            <p>
                                <font color="#78350f">
                                    Browse our latest gadgets below. Open any product to see the full
                                    description, read what other customers say, and share your own
                                    experience.
                                </font>
                            </p>
                        </td>
                        <td width="220" align="right" valign="middle">
                            <table border="0" cellpadding="10" cellspacing="0" bgcolor="#fde68a">
                                <tr>
                                    <td align="center">
                                        <font size="6" color="#92400e"><b><c:out value="${fn:length(products)}"/></b></font>
                                        <br/>
                                        <font color="#92400e" size="2"><b>products in catalog</b></font>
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
                            <h2>&#9670; Our Catalog</h2>
                            <p>
                                <font color="#6b7280">
                                    A curated selection of products, each with its own dedicated
                                    review page. Click <b>"View &amp; Review"</b> to read details
                                    and share your thoughts.
                                </font>
                            </p>
                            <hr/>

                            <c:choose>
                                <c:when test="${empty products}">
                                    <table width="100%" bgcolor="#f9fafb" cellpadding="30" cellspacing="0" border="0">
                                        <tr>
                                            <td align="center">
                                                <font color="#6b7280" size="3">
                                                    <i>The catalog is empty right now.</i>
                                                </font>
                                                <c:if test="${role eq 'ADMIN'}">
                                                    <br/><br/>
                                                    <font color="#6b7280" size="2">
                                                        As an admin you can add the first product using
                                                        the form below.
                                                    </font>
                                                </c:if>
                                            </td>
                                        </tr>
                                    </table>
                                </c:when>
                                <c:otherwise>
                                    <table width="100%" border="1" cellpadding="12" cellspacing="0" bgcolor="#ffffff">
                                        <thead bgcolor="#1f2937">
                                            <tr>
                                                <th align="left" width="50">
                                                    <font color="#fbbf24"><b>#</b></font>
                                                </th>
                                                <th align="left">
                                                    <font color="#fbbf24"><b>Item</b></font>
                                                </th>
                                                <th align="right" width="120">
                                                    <font color="#fbbf24"><b>Price</b></font>
                                                </th>
                                                <th align="left">
                                                    <font color="#fbbf24"><b>Description</b></font>
                                                </th>
                                                <th align="center" width="160">
                                                    <font color="#fbbf24"><b>Action</b></font>
                                                </th>
                                                <c:if test="${role eq 'ADMIN'}">
                                                    <th align="center" width="120">
                                                        <font color="#fbbf24"><b>Admin</b></font>
                                                    </th>
                                                </c:if>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="p" items="${products}" varStatus="loop">
                                                <tr bgcolor="${loop.index mod 2 eq 0 ? '#ffffff' : '#f9fafb'}" valign="top">
                                                    <td>
                                                        <font color="#9ca3af"><b>#<c:out value="${p.id}"/></b></font>
                                                    </td>
                                                    <td>
                                                        <a href="${pageContext.request.contextPath}/product?id=${p.id}">
                                                            <b><c:out value="${p.item}"/></b>
                                                        </a>
                                                    </td>
                                                    <td align="right">
                                                        <font color="#15803d" size="3">
                                                            <b>$<c:out value="${p.price}"/></b>
                                                        </font>
                                                    </td>
                                                    <td>
                                                        <small>
                                                            <c:choose>
                                                                <c:when test="${empty p.description}">
                                                                    <font color="#9ca3af"><i>No description provided.</i></font>
                                                                </c:when>
                                                                <c:otherwise>
                                                                    <c:out value="${p.description}"/>
                                                                </c:otherwise>
                                                            </c:choose>
                                                        </small>
                                                    </td>
                                                    <td align="center">
                                                        <a href="${pageContext.request.contextPath}/product?id=${p.id}">
                                                            <b>View &amp; Review &rarr;</b>
                                                        </a>
                                                    </td>
                                                    <c:if test="${role eq 'ADMIN'}">
                                                        <td align="center">
                                                            <form method="post"
                                                                  action="${pageContext.request.contextPath}/delete-product">
                                                                <input type="hidden" name="id" value="${p.id}"/>
                                                                <button type="submit"><b>Remove</b></button>
                                                            </form>
                                                        </td>
                                                    </c:if>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>

                                    <p>
                                        <small>
                                            <font color="#6b7280">
                                                &#9432; Removing a product also deletes every review
                                                that customers have left on it.
                                            </font>
                                        </small>
                                    </p>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>

        <c:if test="${role eq 'ADMIN'}">
            <tr><td height="20"></td></tr>
            <tr>
                <td bgcolor="#ffffff">
                    <table width="100%" border="0" cellpadding="22" cellspacing="0">
                        <tr>
                            <td>
                                <details>
                                    <summary>
                                        <font size="3"><b>&#10010; Add a new product to the catalog</b></font>
                                    </summary>
                                    <br/>
                                    <p>
                                        <font color="#6b7280">
                                            Fill in the details below. Once saved, the product appears
                                            in the catalog immediately and customers can start reviewing it.
                                        </font>
                                    </p>
                                    <fieldset>
                                        <legend>&nbsp;<b>Product details</b>&nbsp;</legend>
                                        <form method="post"
                                              action="${pageContext.request.contextPath}/add-product">
                                            <table border="0" cellpadding="8" cellspacing="0">
                                                <tr>
                                                    <td width="140" valign="top">
                                                        <label for="item"><b>Item name</b></label>
                                                    </td>
                                                    <td>
                                                        <input type="text" id="item" name="item"
                                                               size="50" required minlength="2" maxlength="255"/>
                                                        <br/>
                                                        <font color="#6b7280" size="2">
                                                            E.g. "Wireless Earbuds Pro"
                                                        </font>
                                                    </td>
                                                </tr>
                                                <tr>
                                                    <td valign="top">
                                                        <label for="price"><b>Price (USD)</b></label>
                                                    </td>
                                                    <td>
                                                        $&nbsp;<input type="number" id="price" name="price"
                                                               step="0.01" min="0.01" required size="12"/>
                                                    </td>
                                                </tr>
                                                <tr>
                                                    <td valign="top">
                                                        <label for="description"><b>Description</b></label>
                                                    </td>
                                                    <td>
                                                        <textarea id="description" name="description"
                                                                  rows="4" cols="55" maxlength="1000"
                                                                  placeholder="Highlight key features, materials, who it is for..."></textarea>
                                                        <br/>
                                                        <font color="#6b7280" size="2">
                                                            Up to 1000 characters
                                                        </font>
                                                    </td>
                                                </tr>
                                                <tr>
                                                    <td></td>
                                                    <td>
                                                        <button type="submit"><b>Save product to catalog</b></button>
                                                    </td>
                                                </tr>
                                            </table>
                                        </form>
                                    </fieldset>
                                </details>
                            </td>
                        </tr>
                    </table>
                </td>
            </tr>
        </c:if>

        <tr><td height="20"></td></tr>
        <tr>
            <td bgcolor="#fef2f2">
                <table width="100%" border="0" cellpadding="22" cellspacing="0">
                    <tr>
                        <td>
                            <details>
                                <summary>
                                    <font size="3" color="#991b1b"><b>&#9888; Danger zone</b></font>
                                </summary>
                                <p>
                                    <font color="#7f1d1d">
                                        Deleting your account will <b>permanently</b> remove your
                                        profile and every review you have posted on Dahab-Tech.
                                        This action cannot be undone.
                                    </font>
                                </p>
                                <form method="post"
                                      action="${pageContext.request.contextPath}/delete-account">
                                    <button type="submit"><b>Delete my account permanently</b></button>
                                </form>
                            </details>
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
