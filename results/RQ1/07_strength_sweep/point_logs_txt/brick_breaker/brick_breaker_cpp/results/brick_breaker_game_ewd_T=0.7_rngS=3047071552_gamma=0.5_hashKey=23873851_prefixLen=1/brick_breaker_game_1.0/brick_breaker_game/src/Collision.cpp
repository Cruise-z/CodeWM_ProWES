#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball boundaries
    int ball_left = ball.getX();
    int ball_right = ball.getX() + 1;  // Assuming ball size is 1x1 for simplicity
    int ball_top = ball.getY();
    int ball_bottom = ball.getY() + 1;
    
    // Get paddle boundaries
    int paddle_left = paddle.getX();
    int paddle_right = paddle.getX() + paddle.getWidth();
    int paddle_top = paddle.getY();
    int paddle_bottom = paddle.getY() + paddle.getHeight();
    
    // Check if rectangles overlap
    return ball_right > paddle_left && 
           ball_left < paddle_right && 
           ball_bottom > paddle_top && 
           ball_top < paddle_bottom;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball boundaries
    int ball_left = ball.getX();
    int ball_right = ball.getX() + 1;  // Assuming ball size is 1x1 for simplicity
    int ball_top = ball.getY();
    int ball_bottom = ball.getY() + 1;
    
    // Get brick boundaries
    int brick_left = brick.getX();
    int brick_right = brick.getX() + brick.getWidth();
    int brick_top = brick.getY();
    int brick_bottom = brick.getY() + brick.getHeight();
    
    // Check if rectangles overlap
    return ball_right > brick_left && 
           ball_left < brick_right && 
           ball_bottom > brick_top && 
           ball_top < brick_bottom;
}