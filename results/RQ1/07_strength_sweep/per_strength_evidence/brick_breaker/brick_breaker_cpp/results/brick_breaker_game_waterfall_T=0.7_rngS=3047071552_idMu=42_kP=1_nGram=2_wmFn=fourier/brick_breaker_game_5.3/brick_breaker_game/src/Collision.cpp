#include "Collision.h"
#include <cmath>

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) {
    float ball_right = ball.get_x() + ball.get_radius();
    float ball_left = ball.get_x() - ball.get_radius();
    float ball_top = ball.get_y() - ball.get_radius();
    float ball_bottom = ball.get_y() + ball.get_radius();
    
    float paddle_right = paddle.get_x() + paddle.get_width();
    float paddle_left = paddle.get_x();
    float paddle_top = paddle.get_y();
    float paddle_bottom = paddle.get_y() + paddle.get_height();
    
    return ball_right > paddle_left && 
           ball_left < paddle_right && 
           ball_bottom > paddle_top && 
           ball_top < paddle_bottom;
}

bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) {
    float ball_right = ball.get_x() + ball.get_radius();
    float ball_left = ball.get_x() - ball.get_radius();
    float ball_top = ball.get_y() - ball.get_radius();
    float ball_bottom = ball.get_y() + ball.get_radius();
    
    float brick_right = brick.get_x() + brick.get_width();
    float brick_left = brick.get_x();
    float brick_top = brick.get_y();
    float brick_bottom = brick.get_y() + brick.get_height();
    
    return ball_right > brick_left && 
           ball_left < brick_right && 
           ball_bottom > brick_top && 
           ball_top < brick_bottom;
}

bool Collision::detectBallWalls(const Ball& ball) {
    // Assuming screen boundaries for simplicity
    // Left and right walls
    if (ball.get_x() - ball.get_radius() <= 0 || 
        ball.get_x() + ball.get_radius() >= 400) {
        return true;
    }
    
    // Top wall
    if (ball.get_y() - ball.get_radius() <= 0) {
        return true;
    }
    
    return false;
}

void Collision::handleBallPaddleCollision(Ball& ball, const Paddle& paddle) {
    // Reverse the vertical direction
    float new_dy = -ball.get_y();
    ball.set_velocity(ball.get_x(), new_dy);
    
    // Add some horizontal movement based on where the ball hits the paddle
    float hit_pos = (ball.get_x() - paddle.get_x()) / paddle.get_width();
    float new_dx = (hit_pos - 0.5f) * 4.0f; // Adjust the multiplier for more/less angle variation
    ball.set_velocity(new_dx, ball.get_y());
}

void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) {
    // Simple bounce - reverse the Y velocity
    float new_dy = -ball.get_y();
    ball.set_velocity(ball.get_x(), new_dy);
}