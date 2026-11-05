#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 units
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontal_collision = (ball_x + ball_radius >= paddle_x) && 
                                (ball_x - ball_radius <= paddle_x + paddle_width);
    
    // Check if ball is within paddle's vertical bounds
    bool vertical_collision = (ball_y + ball_radius >= paddle_y) && 
                              (ball_y - ball_radius <= paddle_y + paddle_height);
    
    return horizontal_collision && vertical_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 units
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontal_collision = (ball_x + ball_radius >= brick_x) && 
                                (ball_x - ball_radius <= brick_x + brick_width);
    
    // Check if ball is within brick's vertical bounds
    bool vertical_collision = (ball_y + ball_radius >= brick_y) && 
                              (ball_y - ball_radius <= brick_y + brick_height);
    
    return horizontal_collision && vertical_collision;
}

// Detect collision between two bricks
bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    float brick1_x = brick1.getX();
    float brick1_y = brick1.getY();
    float brick1_width = brick1.getWidth();
    float brick1_height = brick1.getHeight();
    
    float brick2_x = brick2.getX();
    float brick2_y = brick2.getY();
    float brick2_width = brick2.getWidth();
    float brick2_height = brick2.getHeight();
    
    // Check if bricks overlap horizontally
    bool horizontal_collision = (brick1_x < brick2_x + brick2_width) && 
                                (brick1_x + brick1_width > brick2_x);
    
    // Check if bricks overlap vertically
    bool vertical_collision = (brick1_y < brick2_y + brick2_height) && 
                              (brick1_y + brick1_height > brick2_y);
    
    return horizontal_collision && vertical_collision;
}