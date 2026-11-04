#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    // Get paddle position and dimensions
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
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    // Get brick position and dimensions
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
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

bool Collision::detectWallCollision(const Ball& ball, float window_height) const {
    // Get ball position and dimensions
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    // Check if ball hits top or bottom wall
    return (ball_y - ball_radius <= 0) || (ball_y + ball_radius >= window_height);
}