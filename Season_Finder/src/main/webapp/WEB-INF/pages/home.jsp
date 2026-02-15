<%@ page isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>

<style>
.season-box {
    display: flex;
    align-items: center;
    justify-content: space-around;
    gap: 30px;
}

.time_line{


 display: flex;
    align-items: center;
    justify-content: space-around;
    gap: 30px;


}

</style>
<div class="season-box">
    <img width="50" height="50" src="leaf.png"  alt="Logo">
    <h3 style="color:green ;font-size: 30px;"> Season Finder</h3>
    
    <a href="https://www.google.com" target="_blank">
    <button style="text-color:black;background:green ;font-size: 40px;" >GitHub</button>
</a>
</div>
<hr>
<h1 style="color:red;text-align: center ">Current Location : <span style="color:orange;">${country} </span></h1>

<h1 style="color:black; text-align:center;font-size: 50px;">
    It's <span style="color:blue">${season.seasonName} </span> Season</h1>
 
<div>
 <c:choose>

   <c:when test="${season.seasonName == 'Winter'}">
       <img width="100%" height="100%" src="winter.jpg" alt="Logo">
   </c:when>

   <c:when test="${season.seasonName == 'Summer'}">
       <img width="100%" height="100%" src="summer.jpg" alt="Logo">
   </c:when>

   <c:when test="${season.seasonName == 'Rainy'}">
       <img width="100%" height="100%" src="monsoon.jpg" alt="Logo">
   </c:when>

   <c:when test="${season.seasonName == 'Spring'}">
       <img width="100%" height="100%" src="spring.jpg" alt="Logo">
   </c:when>
   
   <c:when test="${season.seasonName eq 'Fall'}">
       <img width="100%" height="100%" src="fall.jpg">
   </c:when>

   <c:when test="${season.seasonName eq 'Autumn'}">
       <img width="100%" height="100%" src="autumn.jpg">
   </c:when>

 </c:choose>
</div>

<br><hr>

<h1 style="color: green;"> SEASONAL TIMELINE</h1>
<div class="time_line">

<h2>Season Stating :: <span style="color:red;">${season.startDate} </span></h2>
<h2>Season Ending :: <span style="color:red;">${season.endDate} </span></h2>
<h2>Season RemainingDays :: <span style="color:red;">${season.daysRemaining} </span></h2>
</div>

<br>
<br>
<hr>
<br><br>
<div style="display:flex; justify-content:center; align-items:center;">
<frm:form action="home" method="get">
    <select name="country" onchange="this.form.submit()">
        <option value="India" ${country eq 'India' ? 'selected' : ''}>India</option>
        <option value="USA" ${country eq 'USA' ? 'selected' : ''}>USA</option>
        <option value="Australia" ${country eq 'Australia' ? 'selected' : ''}>Australia</option>
    </select>
</frm:form>
</div>
