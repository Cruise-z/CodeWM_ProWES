#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    int paddle_x = paddle.getPositionX();
    int paddle_y = paddle.getPositionY();
    int paddle_width = paddle.getWidth();
    int paddle_height = paddle.getHeight();
    
    // Check if ball's x position is within paddle's x range
    bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
    
    // Check if ball's y position is within paddle's y range
    bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
    
    // Return true if both x and y collisions occur
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    int brick_x = brick.getPositionX();
    int brick_y = brick.getPositionY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Check if ball's x position is within brick's x range
    bool x_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
    
    // Check if ball's y position is within brick's y range
    bool y_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
    
    // Return true if both x and y collisions occur
    return x_collision && y_collision;
}