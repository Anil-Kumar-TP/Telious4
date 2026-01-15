<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<h2>Gym Subscription Management</h2>

<form method="get" action="/subscribe">
    <label>Select Member:</label>
    <select name="memberId">
        <c:forEach items="${members}" var="m">
            <option value="${m.id}" ${param.memberId == m.id ? 'selected' : ''}>
                ${m.name}
            </option>
        </c:forEach>
    </select>
    <button type="submit">Load Member</button>
</form>

<c:if test="${not empty selectedMember}">
    <div style="border: 1px solid #ccc; padding: 10px; margin: 10px 0;">
        <h3>Member Details</h3>
        Name: ${selectedMember.name} <br/>
        Email: ${selectedMember.email} <br/>
    </div>

    <form method="get" action="/subscribe">
        <input type="hidden" name="memberId" value="${selectedMember.id}" />

        <label>Select Membership Plan:</label>
        <select name="planId">
            <c:forEach items="${plans}" var="p">
                <option value="${p.id}" ${param.planId == p.id ? 'selected' : ''}>
                    ${p.planName} ($${p.price})
                </option>
            </c:forEach>
        </select>
        <button type="submit">Load Plan</button>
    </form>
</c:if>

<c:if test="${not empty selectedPlan}">
    <div style="border: 1px solid #666; padding: 10px; margin: 10px 0;">
        <h3>Plan Details</h3>
        Plan: ${selectedPlan.planName} <br/>
        Price: $${selectedPlan.price} <br/>
        Duration: ${selectedPlan.durationDays} days <br/>
    </div>
</c:if>

<c:if test="${not empty selectedMember and not empty selectedPlan}">
    <hr/>
    <h3>Finalize Subscription</h3>
    <form method="post" action="/subscribe">
        <input type="hidden" name="memberId" value="${selectedMember.id}" />
        <input type="hidden" name="planId" value="${selectedPlan.id}" />

        <label>Start Date:</label>
        <input type="date" name="startDate" required value="<%= java.time.LocalDate.now() %>" /><br/><br/>

        <button type="submit" style="background-color: green; color: white; padding: 10px;">
            Activate Subscription
        </button>
    </form>
</c:if>