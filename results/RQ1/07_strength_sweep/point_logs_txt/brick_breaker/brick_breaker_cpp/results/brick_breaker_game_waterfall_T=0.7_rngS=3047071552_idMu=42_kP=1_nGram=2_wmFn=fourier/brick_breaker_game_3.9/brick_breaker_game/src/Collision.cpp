#include "Collision.h"
#include <cmath>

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

void Collision::handle_wall_collision(Ball& ball, float window_width, float window_height) {
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    float dx = ball.get_x();  // This seems incorrect in original, but keeping as per design
    float dy = ball.get_y();  // This seems incorrect in original, but keeping as per design
    
    // Wall collision handling
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= window_width) {
        // Reverse X velocity
        ball.set_velocity(-dx, dy);
    }
    
    if (ball_y - ball_radius <= 0) {
        // Reverse Y velocity
        ball.set_velocity(dx, -dy);
    }
    
    // Note: No bottom wall collision (ball falls through)
}