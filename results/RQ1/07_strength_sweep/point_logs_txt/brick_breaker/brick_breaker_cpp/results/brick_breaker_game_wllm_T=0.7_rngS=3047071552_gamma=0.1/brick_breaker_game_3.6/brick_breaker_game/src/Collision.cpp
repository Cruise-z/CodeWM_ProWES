#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    float ball_left = ball.getX() - ball.getRadius();
    float ball_right = ball.getX() + ball.getRadius();
    float ball_top = ball.getY() - ball.getRadius();
    float ball_bottom = ball.getY() + ball.getRadius();
    
    float paddle_left = paddle.getX();
    float paddle_right = paddle.getX() + paddle.getWidth();
    float paddle_top = paddle.getY();
    float paddle_bottom = paddle.getY() + paddle.getHeight();
    
    // Check if rectangles overlap
    return ball_right > paddle_left && 
           ball_left < paddle_right && 
           ball_bottom > paddle_top && 
           ball_top < paddle_bottom;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    float ball_left = ball.getX() - ball.getRadius();
    float ball_right = ball.getX() + ball.getRadius();
    float ball_top = ball.getY() - ball.getRadius();
    float ball_bottom = ball.getY() + ball.getRadius();
    
    float brick_left = brick.getX();
    float brick_right = brick.getX() + brick.getWidth();
    float brick_top = brick.getY();
    float brick_bottom = brick.getY() + brick.getHeight();
    
    // Check if rectangles overlap
    return ball_right > brick_left && 
           ball_left < brick_right && 
           ball_bottom > brick_top && 
           ball_top < brick_bottom;
}