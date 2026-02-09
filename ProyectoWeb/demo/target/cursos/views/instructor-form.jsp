<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Formulario Instructor</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow">
                    <div class="card-header bg-success text-white">
                        <h4 class="mb-0">${instructor != null ? 'Editar' : 'Registrar'} Instructor</h4>
                    </div>
                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/InstructorController" method="post">
                            
                            <c:if test="${instructor != null}">
                                <input type="hidden" name="accion" value="actualizar">
                                <input type="hidden" name="id" value="${instructor.id}">
                            </c:if>
                            <c:if test="${instructor == null}">
                                <input type="hidden" name="accion" value="insertar">
                            </c:if>

                            <div class="mb-3">
                                <label class="form-label">Nombre Completo</label>
                                <input type="text" name="nombre" class="form-control" value="${instructor.nombre}" required placeholder="Ej: Juan Pérez">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Correo Electrónico</label>
                                <input type="email" name="email" class="form-control" value="${instructor.email}" required placeholder="Ej: juan@email.com">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Especialidad</label>
                                <input type="text" name="especialidad" class="form-control" value="${instructor.especialidad}" required placeholder="Ej: Java, Python, Redes">
                            </div>

                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-success btn-lg">Guardar Instructor</button>
                                <a href="${pageContext.request.contextPath}/InstructorController" class="btn btn-secondary">Cancelar</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>