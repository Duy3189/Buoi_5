<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Video Management</title>
</head>
<body>
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-video"></i> Video Management</h2>
        <a href="${pageContext.request.contextPath}/admin/video/create" 
           class="btn btn-success">
            <i class="fas fa-plus"></i> Add New Video
        </a>
    </div>

    <!-- Search Form -->
    <div class="card mb-4">
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/admin/video" method="get" class="row g-3">
                <div class="col-md-10">
                    <input type="text" name="q" class="form-control" 
                           placeholder="Search videos by title or description..." 
                           value="${searchQuery}">
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary w-100">
                        <i class="fas fa-search"></i> Search
                    </button>
                </div>
            </form>
        </div>
    </div>

    <div class="card">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-striped table-hover">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Poster</th>
                            <th>Title</th>
                            <th>Category</th>
                            <th>Views</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="video" items="${list}">
                            <tr>
                                <td>${video.videoId}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${not empty video.poster}">
                                            <img src="${pageContext.request.contextPath}${video.poster}" 
                                                 alt="${video.title}" 
                                                 style="width: 80px; height: 60px; object-fit: cover;">
                                        </c:when>
                                        <c:otherwise>
                                            <div style="width: 80px; height: 60px; background: #ddd; display: flex; align-items: center; justify-content: center;">
                                                <i class="fas fa-video text-muted"></i>
                                            </div>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <strong>${video.title}</strong>
                                    <br>
                                    <small class="text-muted">${video.getShortDescription()}</small>
                                </td>
                                <td>
                                    <c:if test="${not empty video.category}">
                                        <span class="badge bg-info">${video.category.categoryname}</span>
                                    </c:if>
                                </td>
                                <td>
                                    <span class="badge bg-secondary">
                                        <i class="fas fa-eye"></i> ${video.views}
                                    </span>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${video.active}">
                                            <span class="badge bg-success">Active</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-danger">Inactive</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/admin/video/edit?id=${video.videoId}" 
                                       class="btn btn-sm btn-warning">
                                        <i class="fas fa-edit"></i> Edit
                                    </a>
                                    <form action="${pageContext.request.contextPath}/admin/video" 
                                          method="post" class="d-inline">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="id" value="${video.videoId}">
                                        <button type="submit" class="btn btn-sm btn-danger" 
                                                onclick="return confirm('Are you sure you want to delete this video?')">
                                            <i class="fas fa-trash"></i> Delete
                                        </button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>

            <c:if test="${empty list}">
                <div class="text-center py-5">
                    <i class="fas fa-video-slash fa-3x text-muted mb-3"></i>
                    <h4 class="text-muted">No videos found</h4>
                    <a href="${pageContext.request.contextPath}/admin/video/create" 
                       class="btn btn-primary mt-3">
                        <i class="fas fa-plus"></i> Create First Video
                    </a>
                </div>
            </c:if>
        </div>
    </div>
</body>
</html>



