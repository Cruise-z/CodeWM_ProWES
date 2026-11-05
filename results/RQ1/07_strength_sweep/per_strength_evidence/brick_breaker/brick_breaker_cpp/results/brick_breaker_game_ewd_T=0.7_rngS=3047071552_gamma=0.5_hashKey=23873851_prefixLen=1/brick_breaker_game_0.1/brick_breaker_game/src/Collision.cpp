#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    
    // Get paddle position and dimensions
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontal_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
    
    // Check if ball is within paddle's vertical bounds
    bool vertical_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    
    // Get brick position and dimensions
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontal_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
    
    // Check if ball is within brick's vertical bounds
    bool vertical_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

bool Collision::detectBoundary(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    
    // Check collision with left or right boundaries
    bool left_boundary = (ball_x <= 0);
    bool right_boundary = (ball_x >= screenWidth);
    
    // Check collision with top or bottom boundaries
    bool top_boundary = (ball_y <= 0);
    bool bottom_boundary = (ball_y >= screenHeight);
    
    // Return true if collision with any boundary occurs
    return left_boundary || right_boundary || top_boundary || bottom_boundary;
}