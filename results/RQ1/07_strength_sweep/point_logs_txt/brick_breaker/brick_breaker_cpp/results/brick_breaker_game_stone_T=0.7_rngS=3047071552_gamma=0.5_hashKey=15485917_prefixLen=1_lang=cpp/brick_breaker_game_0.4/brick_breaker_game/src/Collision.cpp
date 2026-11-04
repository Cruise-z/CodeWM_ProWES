#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get paddle properties
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x - ball_radius < paddle_x + paddle_width &&
            ball_x + ball_radius > paddle_x &&
            ball_y - ball_radius < paddle_y + paddle_height &&
            ball_y + ball_radius > paddle_y);
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get brick properties
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x - ball_radius < brick_x + brick_width &&
            ball_x + ball_radius > brick_x &&
            ball_y - ball_radius < brick_y + brick_height &&
            ball_y + ball_radius > brick_y);
}