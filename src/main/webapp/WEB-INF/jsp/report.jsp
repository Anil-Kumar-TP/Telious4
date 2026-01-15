<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<h2>Gym Subscription Report</h2>

<table border="1" cellpadding="10">
    <thead style="background-color: #f2f2f2;">
        <tr>
            <th>Member Name</th>
            <th>Plan Name</th>
            <th>Start Date</th>
            <th>End Date</th>
            <th>Status</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach items="${reportList}" var="s">
            <tr>
                <td>${s.memberName}</td>
                <td>${s.planName}</td>
                <td>${s.startDate}</td>
                <td>${s.endDate}</td>
                <td>
                    <c:choose>
                        <c:when test="${s.active}">
                            <span style="color: green; font-weight: bold;">Active</span>
                        </c:when>
                        <c:otherwise>
                            <span style="color: red;">Expired</span>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<br/>
<a href="/subscribe">Create New Subscription</a>