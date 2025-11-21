<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Category Form</title>
</head>
<body>
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0">
                        <i class="fas fa-${empty category ? 'plus' : 'edit'}"></i> 
                        ${empty category ? 'Create' : 'Edit'} Category
                    </h4>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/admin/category" 
                          method="post" class="row g-3">
                        
                        <c:if test="${not empty category}">
                            <input type="hidden" name="id" value="${category.categoryId}">
                        </c:if>

                        <!-- Category Name -->
                        <div class="col-12">
                            <label class="form-label">Category Name *</label>
                            <input type="text" class="form-control" name="categoryname" 
                                   value="${category.categoryname}" required>
                        </div>

                        <!-- Category Code -->
                        <div class="col-12">
                            <label class="form-label">Category Code *</label>
                            <input type="text" class="form-control" name="categorycode" 
                                   value="${category.categorycode}" required>
                            <small class="form-text text-muted">Unique code for the category</small>
                        </div>

                        <!-- Status -->
                        <div class="col-12">
                            <div class="form-check form-switch">
                                <input class="form-check-input" type="checkbox" 
                                       name="status" id="status" 
                                       ${not empty category && category.status ? 'checked' : 'checked'}>
                                <label class="form-check-label" for="status">
                                    Active Status
                                </label>
                            </div>
                        </div>

                        <!-- Submit Buttons -->
                        <div class="col-12">
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-save"></i> Save Category
                            </button>
                            <a href="${pageContext.request.contextPath}/admin/category" 
                               class="btn btn-secondary">
                                <i class="fas fa-times"></i> Cancel
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>

