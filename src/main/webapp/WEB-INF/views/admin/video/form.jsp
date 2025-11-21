<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Video Form</title>
    <style>
        .poster-preview {
            max-width: 300px;
            max-height: 200px;
            object-fit: cover;
            border: 2px solid #ddd;
            border-radius: 4px;
        }
    </style>
</head>
<body>
    <div class="row justify-content-center">
        <div class="col-md-10">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0">
                        <i class="fas fa-${empty video ? 'plus' : 'edit'}"></i> 
                        ${empty video ? 'Create' : 'Edit'} Video
                    </h4>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/admin/video" 
                          method="post" enctype="multipart/form-data" class="row g-3">
                        
                        <c:if test="${not empty video}">
                            <input type="hidden" name="id" value="${video.videoId}">
                        </c:if>

                        <!-- Current Poster Preview -->
                        <div class="col-12 text-center">
                            <c:choose>
                                <c:when test="${not empty video && not empty video.poster}">
                                    <img src="${pageContext.request.contextPath}${video.poster}" 
                                         class="poster-preview mb-3" 
                                         alt="Current Poster" id="posterPreview">
                                </c:when>
                                <c:otherwise>
                                    <div class="poster-preview mb-3 d-flex align-items-center justify-content-center bg-light" 
                                         id="posterPreview" style="display: flex !important;">
                                        <i class="fas fa-image fa-3x text-muted"></i>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>

                        <!-- Poster Upload -->
                        <div class="col-12">
                            <label class="form-label">Poster Image</label>
                            <input type="file" class="form-control" name="poster" 
                                   accept="image/*" onchange="previewPoster(this)">
                            <small class="form-text text-muted">Upload a poster image for the video</small>
                        </div>

                        <!-- Title -->
                        <div class="col-12">
                            <label class="form-label">Title *</label>
                            <input type="text" class="form-control" name="title" 
                                   value="${video.title}" required>
                        </div>

                        <!-- Description -->
                        <div class="col-12">
                            <label class="form-label">Description</label>
                            <textarea class="form-control" name="description" rows="5">${video.description}</textarea>
                        </div>

                        <!-- Category -->
                        <div class="col-md-6">
                            <label class="form-label">Category</label>
                            <select class="form-select" name="categoryId">
                                <option value="">-- Select Category --</option>
                                <c:forEach var="cat" items="${categories}">
                                    <option value="${cat.categoryId}" 
                                            ${video.category != null && video.category.categoryId == cat.categoryId ? 'selected' : ''}>
                                        ${cat.categoryname}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>

                        <!-- Active Status -->
                        <div class="col-md-6">
                            <label class="form-label">Status</label>
                            <div class="form-check form-switch mt-2">
                                <input class="form-check-input" type="checkbox" 
                                       name="active" id="active" 
                                       ${not empty video && video.active ? 'checked' : 'checked'}>
                                <label class="form-check-label" for="active">
                                    Active
                                </label>
                            </div>
                        </div>

                        <!-- Submit Buttons -->
                        <div class="col-12">
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-save"></i> Save Video
                            </button>
                            <a href="${pageContext.request.contextPath}/admin/video" 
                               class="btn btn-secondary">
                                <i class="fas fa-times"></i> Cancel
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script>
        function previewPoster(input) {
            if (input.files && input.files[0]) {
                const reader = new FileReader();
                reader.onload = function(e) {
                    const preview = document.getElementById('posterPreview');
                    if (preview.tagName === 'IMG') {
                        preview.src = e.target.result;
                    } else {
                        preview.innerHTML = '<img src="' + e.target.result + '" class="poster-preview" alt="Preview">';
                    }
                }
                reader.readAsDataURL(input.files[0]);
            }
        }
    </script>
</body>
</html>



