#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Check if ball's center is within paddle boundaries
    if (ball_x + ball_radius >= paddle_x && 
        ball_x - ball_radius <= paddle_x + paddle_width &&
        ball_y + ball_radius >= paddle_y && 
        ball_y - ball_radius <= paddle_y + paddle_height) {
        return true;
    }
    
    return false;
}

bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Check if ball's center is within brick boundaries
    if (ball_x + ball_radius >= brick_x && 
        ball_x - ball_radius <= brick_x + brick_width &&
        ball_y + ball_radius >= brick_y && 
        ball_y - ball_radius <= brick_y + brick_height) {
        return true;
    }
    
    return false;
}

bool Collision::detect_wall_collision(const Ball& ball, float screen_width, float screen_height) const {
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Check collision with left or right walls
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= screen_width) {
        return true;
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0) {
        return true;
    }
    
    // Bottom wall collision is handled separately in game loop
    return false;
}