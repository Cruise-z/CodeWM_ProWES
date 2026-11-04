#include "Collision.h"

bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) {
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Check if ball's center is within paddle's bounds
    return (ball_x + ball_radius >= paddle_x && 
            ball_x - ball_radius <= paddle_x + paddle_width &&
            ball_y + ball_radius >= paddle_y && 
            ball_y - ball_radius <= paddle_y + paddle_height);
}

bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) {
    if (brick.is_destroyed()) {
        return false;
    }
    
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Check if ball's center is within brick's bounds
    return (ball_x + ball_radius >= brick_x && 
            ball_x - ball_radius <= brick_x + brick_width &&
            ball_y + ball_radius >= brick_y && 
            ball_y - ball_radius <= brick_y + brick_height);
}

bool Collision::detect_wall_collision(const Ball& ball, float window_width, float window_height) {
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Check collision with left, right, top, and bottom walls
    return (ball_x - ball_radius <= 0 || 
            ball_x + ball_radius >= window_width ||
            ball_y - ball_radius <= 0 || 
            ball_y + ball_radius >= window_height);
}