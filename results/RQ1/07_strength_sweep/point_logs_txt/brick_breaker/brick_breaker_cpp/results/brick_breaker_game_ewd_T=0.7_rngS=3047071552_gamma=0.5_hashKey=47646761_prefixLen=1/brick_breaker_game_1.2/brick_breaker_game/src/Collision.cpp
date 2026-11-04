#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball boundaries
    int ball_left = ball.getX() - 5;   // Assuming ball radius is 5
    int ball_right = ball.getX() + 5;
    int ball_top = ball.getY() - 5;
    int ball_bottom = ball.getY() + 5;
    
    // Get paddle boundaries
    int paddle_left = paddle.getX();
    int paddle_right = paddle.getX() + paddle.getWidth();
    int paddle_top = paddle.getY();
    int paddle_bottom = paddle.getY() + paddle.getHeight();
    
    // Check for collision
    return (ball_right >= paddle_left && 
            ball_left <= paddle_right && 
            ball_bottom >= paddle_top && 
            ball_top <= paddle_bottom);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball boundaries
    int ball_left = ball.getX() - 5;   // Assuming ball radius is 5
    int ball_right = ball.getX() + 5;
    int ball_top = ball.getY() - 5;
    int ball_bottom = ball.getY() + 5;
    
    // Get brick boundaries
    int brick_left = brick.getX();
    int brick_right = brick.getX() + brick.getWidth();
    int brick_top = brick.getY();
    int brick_bottom = brick.getY() + brick.getHeight();
    
    // Check for collision
    return (ball_right >= brick_left && 
            ball_left <= brick_right && 
            ball_bottom >= brick_top && 
            ball_top <= brick_bottom);
}