<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="https://jakarta.ee/taglibs/standard/core" prefix="c" %>
<html>
<head>
    <title>Statistiques des recherches</title>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
<h2>Statistiques des recherches par type de salle</h2>

<canvas id="chartSalle" width="600" height="400"></canvas>

<script>
    const labels = [<c:forEach var="r" items="${results}">'${r[0]}',</c:forEach>];
    const data = [<c:forEach var="r" items="${results}">${r[1]},</c:forEach>];

    new Chart(document.getElementById('chartSalle'), {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [{
                label: 'Nombre de recherches',
                data: data,
                backgroundColor: 'rgba(75, 192, 192, 0.6)'
            }]
        },
        options: {
            responsive: true,
            scales: {
                y: { beginAtZero: true }
            }
        }
    });
</script>

<a href="${pageContext.request.contextPath}/user/recherche">Nouvelle recherche</a>
</body>
</html>
