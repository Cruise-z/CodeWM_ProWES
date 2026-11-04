#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <cmath>

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball's edges are within paddle's boundaries
    return (ball_x + ball_radius >= paddle_x && 
            ball_x - ball_radius <= paddle_x + paddle_width &&
            ball_y + ball_radius >= paddle_y && 
            ball_y - ball_radius <= paddle_y + paddle_height);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball's edges are within brick's boundaries
    return (ball_x + ball_radius >= brick_x && 
            ball_x - ball_radius <= brick_x + brick_width &&
            ball_y + ball_radius >= brick_y && 
            ball_y - ball_radius <= brick_y + brick_height);
}

bool Collision::detect(const Ball& ball1, const Ball& ball2) const {
    float dx = ball1.getX() - ball2.getX();
    float dy = ball1.getY() - ball2.getY();
    float distance = std::sqrt(dx * dx + dy * dy);
    return distance < (ball1.getRadius() + ball2.getRadius());
}