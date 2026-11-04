#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball boundaries
    int ball_left = ball.get_x();
    int ball_right = ball.get_x() + 1;  // Assuming ball size is 1x1 for simplicity
    int ball_top = ball.get_y();
    int ball_bottom = ball.get_y() + 1;
    
    // Get paddle boundaries
    int paddle_left = paddle.get_x();
    int paddle_right = paddle.get_x() + paddle.get_width();
    int paddle_top = paddle.get_y();
    int paddle_bottom = paddle.get_y() + paddle.get_height();
    
    // Check if rectangles overlap
    return ball_right > paddle_left && 
           ball_left < paddle_right && 
           ball_bottom > paddle_top && 
           ball_top < paddle_bottom;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball boundaries
    int ball_left = ball.get_x();
    int ball_right = ball.get_x() + 1;  // Assuming ball size is 1x1 for simplicity
    int ball_top = ball.get_y();
    int ball_bottom = ball.get_y() + 1;
    
    // Get brick boundaries
    int brick_left = brick.get_x();
    int brick_right = brick.get_x() + brick.get_width();
    int brick_top = brick.get_y();
    int brick_bottom = brick.get_y() + brick.get_height();
    
    // Check if rectangles overlap
    return ball_right > brick_left && 
           ball_left < brick_right && 
           ball_bottom > brick_top && 
           ball_top < brick_bottom;
}