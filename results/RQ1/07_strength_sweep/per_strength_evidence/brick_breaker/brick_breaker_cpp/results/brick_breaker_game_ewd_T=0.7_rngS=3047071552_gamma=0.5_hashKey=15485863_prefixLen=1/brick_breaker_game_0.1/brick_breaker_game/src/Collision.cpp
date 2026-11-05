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
    // Get ball and paddle positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 5.0f; // Assuming a fixed radius for the ball
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball's center is within paddle's boundaries
    if (ball_x + ball_radius >= paddle_x && 
        ball_x - ball_radius <= paddle_x + paddle_width &&
        ball_y + ball_radius >= paddle_y && 
        ball_y - ball_radius <= paddle_y + paddle_height) {
        return true;
    }
    
    return false;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 5.0f; // Assuming a fixed radius for the ball
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball's center is within brick's boundaries
    if (ball_x + ball_radius >= brick_x && 
        ball_x - ball_radius <= brick_x + brick_width &&
        ball_y + ball_radius >= brick_y && 
        ball_y - ball_radius <= brick_y + brick_height) {
        return true;
    }
    
    return false;
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float window_height) const {
    // Get ball position and radius
    float ball_y = ball.getY();
    float ball_radius = 5.0f; // Assuming a fixed radius for the ball
    
    // Check collision with top or bottom walls
    if (ball_y - ball_radius <= 0 || ball_y + ball_radius >= window_height) {
        return true;
    }
    
    return false;
}