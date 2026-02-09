<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Formulario Curso</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow">
                    <div class="card-header bg-success text-white">
                        <h4 class="mb-0">${curso != null ? 'Editar' : 'Registrar'} Curso</h4>
                    </div>
                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/CursoController" method="post">
                            
                            <c:if test="${curso != null}">
                                <input type="hidden" name="accion" value="actualizar">
                                <input type="hidden" name="id" value="${curso.id}">
                            </c:if>
                            <c:if test="${curso == null}">
                                <input type="hidden" name="accion" value="insertar">
                            </c:if>

                            <div class="mb-3">
                                <label class="form-label">Título del Curso</label>
                                <input type="text" name="titulo" class="form-control" value="${curso.titulo}" required placeholder="Ej: Introducción a Java">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Descripción</label>
                                <textarea name="descripcion" class="form-control" rows="3" required>${curso.descripcion}</textarea>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Nivel</label>
                                <select name="nivel" class="form-select">
                                    <option value="Basico" ${curso.nivel == 'Basico' ? 'selected' : ''}>Básico</option>
                                    <option value="Intermedio" ${curso.nivel == 'Intermedio' ? 'selected' : ''}>Intermedio</option>
                                    <option value="Avanzado" ${curso.nivel == 'Avanzado' ? 'selected' : ''}>Avanzado</option>
                                </select>
                            </div>

                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">ID Instructor (Num)</label>
                                    <input type="number" name="idInstructor" class="form-control" value="${curso.idInstructor}" required>
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">ID Categoría (Num)</label>
                                    <input type="number" name="idCategoria" class="form-control" value="${curso.idCategoria}">
                                </div>
                            </div>

                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-success btn-lg">Guardar Curso</button>
                                <a href="${pageContext.request.contextPath}/CursoController" class="btn btn-secondary">Cancelar</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>