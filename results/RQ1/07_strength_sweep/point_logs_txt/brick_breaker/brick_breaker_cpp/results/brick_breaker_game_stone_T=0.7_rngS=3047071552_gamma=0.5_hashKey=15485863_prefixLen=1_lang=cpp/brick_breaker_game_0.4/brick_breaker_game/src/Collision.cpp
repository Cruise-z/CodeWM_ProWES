#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and velocity
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Get paddle position and dimensions
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x position is within paddle's x bounds
    bool x_collision = (ball_x + ball_radius >= paddle_x) && 
                       (ball_x - ball_radius <= paddle_x + paddle_width);
    
    // Check if ball's y position is within paddle's y bounds
    bool y_collision = (ball_y + ball_radius >= paddle_y) && 
                       (ball_y - ball_radius <= paddle_y + paddle_height);
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and velocity
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Get brick position and dimensions
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x position is within brick's x bounds
    bool x_collision = (ball_x + ball_radius >= brick_x) && 
                       (ball_x - ball_radius <= brick_x + brick_width);
    
    // Check if ball's y position is within brick's y bounds
    bool y_collision = (ball_y + ball_radius >= brick_y) && 
                       (ball_y - ball_radius <= brick_y + brick_height);
    
    return x_collision && y_collision;
}

// Detect wall collision
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Check collision with left and right walls
    bool left_wall_collision = (ball_x - ball_radius <= 0);
    bool right_wall_collision = (ball_x + ball_radius >= screenWidth);
    
    // Check collision with top wall
    bool top_wall_collision = (ball_y - ball_radius <= 0);
    
    // Return true if any wall collision occurred
    return left_wall_collision || right_wall_collision || top_wall_collision;
}