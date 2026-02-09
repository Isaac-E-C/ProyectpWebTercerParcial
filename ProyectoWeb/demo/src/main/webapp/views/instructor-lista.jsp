<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Instructores</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">Sistema Escolar</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/InstructorController">Instructores</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/CursoController">Cursos</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="card shadow-sm">
            <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
                <h4 class="mb-0">Lista de Instructores</h4>
                <a href="${pageContext.request.contextPath}/InstructorController?accion=nuevo" class="btn btn-light btn-sm">
                    + Nuevo Instructor
                </a>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-striped table-hover align-middle">
                        <thead class="table-dark">
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>Email</th>
                                <th>Especialidad</th>
                                <th class="text-center">Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="inst" items="${listInstructores}">
                                <tr>
                                    <td>${inst.id}</td>
                                    <td><strong>${inst.nombre}</strong></td>
                                    <td>${inst.email}</td>
                                    <td><span class="badge bg-info text-dark">${inst.especialidad}</span></td>
                                    <td class="text-center">
                                        <a href="InstructorController?accion=editar&id=${inst.id}" class="btn btn-warning btn-sm">Editar</a>
                                        <a href="InstructorController?accion=eliminar&id=${inst.id}" class="btn btn-danger btn-sm" onclick="return confirm('¿Estás seguro de eliminar este instructor?');">Eliminar</a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty listInstructores}">
                                <tr>
                                    <td colspan="5" class="text-center text-muted">No hay instructores registrados.</td>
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