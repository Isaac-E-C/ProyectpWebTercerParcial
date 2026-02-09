<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Cursos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">Sistema Escolar</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/InstructorController">Instructores</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/CursoController">Cursos</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="card shadow-sm">
            <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
                <h4 class="mb-0">Lista de Cursos</h4>
                <a href="${pageContext.request.contextPath}/CursoController?accion=nuevo" class="btn btn-light btn-sm">
                    + Nuevo Curso
                </a>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-striped table-hover align-middle">
                        <thead class="table-dark">
                            <tr>
                                <th>ID</th>
                                <th>Título</th>
                                <th>Descripción</th>
                                <th>Nivel</th>
                                <th>ID Inst.</th>
                                <th class="text-center">Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="c" items="${listCurso}">
                                <tr>
                                    <td>${c.id}</td>
                                    <td><strong>${c.titulo}</strong></td>
                                    <td>${c.descripcion}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${c.nivel == 'Basico'}"><span class="badge bg-success">Básico</span></c:when>
                                            <c:when test="${c.nivel == 'Intermedio'}"><span class="badge bg-warning text-dark">Intermedio</span></c:when>
                                            <c:otherwise><span class="badge bg-danger">Avanzado</span></c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>${c.idInstructor}</td>
                                    <td class="text-center">
                                        <a href="CursoController?accion=editar&id=${c.id}" class="btn btn-warning btn-sm">Editar</a>
                                        <a href="CursoController?accion=eliminar&id=${c.id}" class="btn btn-danger btn-sm" onclick="return confirm('¿Eliminar este curso?');">Eliminar</a>
                                    </td>
                                </tr>
                            </c:forEach>
                             <c:if test="${empty listCurso}">
                                <tr>
                                    <td colspan="6" class="text-center text-muted">No hay cursos registrados.</td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>