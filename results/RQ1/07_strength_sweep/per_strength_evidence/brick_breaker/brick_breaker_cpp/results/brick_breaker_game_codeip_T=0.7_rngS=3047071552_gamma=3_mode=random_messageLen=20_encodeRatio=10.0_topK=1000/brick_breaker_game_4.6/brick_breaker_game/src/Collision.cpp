#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <cmath>

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    
    // Get paddle position and dimensions
    double paddle_x = paddle.getX();
    double paddle_y = paddle.getY();
    double paddle_width = paddle.getWidth();
    double paddle_height = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x coordinate is within paddle's x range
    bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
    
    // Check if ball's y coordinate is within paddle's y range
    bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
    
    // Return true if both x and y collisions occur
    return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    
    // Get brick position and dimensions
    double brick_x = brick.getX();
    double brick_y = brick.getY();
    double brick_width = brick.getWidth();
    double brick_height = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x coordinate is within brick's x range
    bool x_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
    
    // Check if ball's y coordinate is within brick's y range
    bool y_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
    
    // Return true if both x and y collisions occur
    return x_collision && y_collision;
}