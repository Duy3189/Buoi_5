<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Profile</title>
    <style>
        .profile-img {
            width: 150px;
            height: 150px;
            object-fit: cover;
            border: 3px solid #007bff;
        }
        .upload-area {
            border: 2px dashed #ccc;
            padding: 20px;
            text-align: center;
            cursor: pointer;
        }
    </style>
</head>
<body>
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0"><i class="fas fa-user-edit"></i> Update Profile</h4>
                </div>
                <div class="card-body">
                    
                    <c:if test="${not empty param.success}">
                        <div class="alert alert-success alert-dismissible fade show">
                            <strong>Success!</strong> Profile updated successfully.
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/profile" 
                          method="post" enctype="multipart/form-data" class="row g-3">
                        
                        <!-- Current Avatar -->
                        <div class="col-12 text-center">
                            <c:choose>
                                <c:when test="${not empty user.images}">
                                    <img src="${pageContext.request.contextPath}${user.images}" 
                                         class="profile-img rounded-circle mb-3" 
                                         alt="Profile Image">
                                </c:when>
                                <c:otherwise>
                                    <img src="https://via.placeholder.com/150" 
                                         class="profile-img rounded-circle mb-3" 
                                         alt="Default Profile">
                                </c:otherwise>
                            </c:choose>
                        </div>

                        <!-- Image Upload -->
                        <div class="col-12">
                            <label class="form-label">Profile Image</label>
                            <input type="file" class="form-control" name="image" 
                                   accept="image/*" onchange="previewImage(this)">
                        </div>

                        <!-- Username (disabled) -->
                        <div class="col-md-6">
                            <label class="form-label">Username</label>
                            <input type="text" class="form-control" 
                                   value="${user.username}" disabled>
                        </div>

                        <!-- Email -->
                        <div class="col-md-6">
                            <label class="form-label">Email</label>
                            <input type="email" class="form-control" 
                                   value="${user.email}" disabled>
                        </div>

                        <!-- Fullname -->
                        <div class="col-md-6">
                            <label class="form-label">Full Name *</label>
                            <input type="text" class="form-control" name="fullname" 
                                   value="${user.fullname}" required>
                        </div>

                        <!-- Phone -->
                        <div class="col-md-6">
                            <label class="form-label">Phone</label>
                            <input type="tel" class="form-control" name="phone" 
                                   value="${user.phone}">
                        </div>

                        <!-- Submit Buttons -->
                        <div class="col-12">
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-save"></i> Update Profile
                            </button>
                            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">
                                <i class="fas fa-home"></i> Back to Home
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script>
        function previewImage(input) {
            if (input.files && input.files[0]) {
                const reader = new FileReader();
                reader.onload = function(e) {
                    // Update image preview
                    const img = document.querySelector('.profile-img');
                    img.src = e.target.result;
                }
                reader.readAsDataURL(input.files[0]);
            }
        }
    </script>
</body>
</html>