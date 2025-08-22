$(document).ready(function() {
    // 加载所有评论
    function loadComments() {
        $.get('/comments/all', function(comments) {
            $('#comments-container').empty();
            $('#comment-count').text(comments.length);
            $('#total-comments').text(comments.length);

            if (comments.length === 0) {
                $('#comments-container').html(`
                    <div class="alert alert-info text-center">
                        <i class="fas fa-info-circle me-2"></i>暂无评论，成为第一个评论者吧！
                    </div>
                `);
                return;
            }

            comments.forEach(comments => {
                const date = new Date(comments.createdAt);
                const formattedDate = `${date.getFullYear()}-${(date.getMonth()+1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')} ${date.getHours().toString().padStart(2, '0')}:${date.getMinutes().toString().padStart(2, '0')}`;

                const commentHtml = `
                <div class="card mb-3">
                    <div class="card-body">
                        <div class="d-flex">
                            <div class="avatar me-3" style="background-color: ${comments.avatarColor}">
                                ${comments.username.charAt(0)}
                            </div>
                            <div class="flex-grow-1">
                                <div class="d-flex justify-content-between align-items-center mb-2">
                                    <h5 class="mb-0">${comments.username}</h5>
                                    <small class="text-muted">${formattedDate}</small>
                                </div>
                                <p class="mb-0">${comments.content}</p>
                                <div class="mt-2">
                                    <button class="btn btn-sm btn-outline-primary reply-btn">
                                        <i class="fas fa-reply me-1"></i>回复
                                    </button>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                `;

                $('#comments-container').append(commentHtml);
            });
        });
    }

    // 提交评论表单
    $('#comment-form').submit(function(e) {
        e.preventDefault();

        const comments = {
            username: $('#username').val(),
            email: $('#email').val(),
            content: $('#content').val()
        };

        $.ajax({
            type: 'POST',
            url: '/comments',
            contentType: 'application/json',
            data: JSON.stringify(comments),
            success: function() {
                // 清空表单
                $('#username').val('');
                $('#email').val('');
                $('#content').val('');

                // 重新加载评论
                loadComments();

                // 显示成功消息
                const successAlert = `
                <div class="alert alert-success alert-dismissible fade show mt-3" role="alert">
                    <i class="fas fa-check-circle me-2"></i>评论提交成功！
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
                `;

                $('#comment-form').after(successAlert);
            },
            error: function() {
                const errorAlert = `
                <div class="alert alert-danger alert-dismissible fade show mt-3" role="alert">
                    <i class="fas fa-exclamation-triangle me-2"></i>评论提交失败，请重试！
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
                `;

                $('#comment-form').after(errorAlert);
            }
        });
    });

    // 初始加载评论
    loadComments();
});