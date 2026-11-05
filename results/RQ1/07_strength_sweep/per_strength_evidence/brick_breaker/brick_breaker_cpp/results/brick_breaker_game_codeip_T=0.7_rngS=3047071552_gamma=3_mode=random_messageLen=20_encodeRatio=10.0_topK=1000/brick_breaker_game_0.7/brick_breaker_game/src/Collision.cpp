#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    
    // Get paddle position and dimensions
    int paddle_x = paddle.getPositionX();
    int paddle_y = paddle.getPositionY();
    int paddle_width = paddle.getWidth();
    int paddle_height = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x >= paddle_x && 
            ball_x <= paddle_x + paddle_width &&
            ball_y >= paddle_y && 
            ball_y <= paddle_y + paddle_height);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    
    // Get brick position and dimensions
    int brick_x = brick.getPositionX();
    int brick_y = brick.getPositionY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x >= brick_x && 
            ball_x <= brick_x + brick_width &&
            ball_y >= brick_y && 
            ball_y <= brick_y + brick_height);
}