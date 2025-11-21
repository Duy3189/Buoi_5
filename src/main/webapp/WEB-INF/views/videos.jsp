<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Video Search</title>
</head>
<body>
    <div class="row mb-4">
        <div class="col-md-8 mx-auto">
            <form action="${pageContext.request.contextPath}/videos" method="get" class="d-flex">
                <input type="text" name="q" class="form-control me-2" 
                       placeholder="Search videos..." value="${param.q}">
                <button type="submit" class="btn btn-primary">
                    <i class="fas fa-search"></i> Search
                </button>
            </form>
        </div>
    </div>

    <c:if test="${not empty param.q}">
        <div class="alert alert-info">
            Search results for: <strong>${param.q}</strong>
        </div>
    </c:if>

    <div class="row">
        <c:forEach var="video" items="${list}">
            <div class="col-md-4 mb-4">
                <div class="card h-100">
                    <img src="${video.poster}" class="card-img-top" 
                         alt="${video.title}" style="height: 200px; object-fit: cover;">
                    <div class="card-body">
                        <h5 class="card-title">${video.title}</h5>
                        <p class="card-text text-muted small">
                            ${video.description}
                        </p>
                        <div class="d-flex justify-content-between align-items-center">
                            <span class="badge bg-primary">
                                <i class="fas fa-eye"></i> ${video.views} views
                            </span>
                            <c:if test="${video.active}">
                                <span class="badge bg-success">Active</span>
                            </c:if>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>

    <c:if test="${empty list}">
        <div class="text-center py-5">
            <i class="fas fa-video-slash fa-3x text-muted mb-3"></i>
            <h4 class="text-muted">No videos found</h4>
        </div>
    </c:if>
</body>
</html>