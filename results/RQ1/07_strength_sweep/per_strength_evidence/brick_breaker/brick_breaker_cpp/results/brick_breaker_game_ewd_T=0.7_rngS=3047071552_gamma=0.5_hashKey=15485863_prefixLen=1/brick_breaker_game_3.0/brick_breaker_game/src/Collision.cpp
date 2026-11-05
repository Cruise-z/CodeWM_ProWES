#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and size
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    int ball_dx = ball.getDX();
    int ball_dy = ball.getDY();
    
    // Get paddle position and size
    int paddle_x = paddle.getX();
    int paddle_y = paddle.getY();
    int paddle_width = paddle.getWidth();
    int paddle_height = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x-coordinate is within paddle's x-range
    bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
    
    // Check if ball's y-coordinate is within paddle's y-range
    bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
    
    // Return true if both x and y collisions occur
    return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and size
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    int ball_dx = ball.getDX();
    int ball_dy = ball.getDY();
    
    // Get brick position and size
    int brick_x = brick.getX();
    int brick_y = brick.getY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x-coordinate is within brick's x-range
    bool x_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
    
    // Check if ball's y-coordinate is within brick's y-range
    bool y_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
    
    // Return true if both x and y collisions occur
    return x_collision && y_collision;
}