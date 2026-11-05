#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    int paddle_x = paddle.getX();
    int paddle_y = paddle.getY();
    int paddle_width = paddle.getWidth();
    int paddle_height = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    if (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width) {
        // Check if ball is within paddle's vertical bounds
        if (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height) {
            return true;
        }
    }
    
    return false;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    int brick_x = brick.getX();
    int brick_y = brick.getY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    if (ball_x >= brick_x && ball_x <= brick_x + brick_width) {
        // Check if ball is within brick's vertical bounds
        if (ball_y >= brick_y && ball_y <= brick_y + brick_height) {
            return true;
        }
    }
    
    return false;
}