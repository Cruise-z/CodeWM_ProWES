#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 5.0f; // Assuming ball radius is 5.0f
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x + ball_radius >= paddle_x && 
            ball_x - ball_radius <= paddle_x + paddle_width &&
            ball_y + ball_radius >= paddle_y && 
            ball_y - ball_radius <= paddle_y + paddle_height);
}

// Detect collision between ball and brick
bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) const {
    // Get ball and brick positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 5.0f; // Assuming ball radius is 5.0f
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Only check collision if brick is not destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x + ball_radius >= brick_x && 
            ball_x - ball_radius <= brick_x + brick_width &&
            ball_y + ball_radius >= brick_y && 
            ball_y - ball_radius <= brick_y + brick_height);
}

// Handle collision response when ball hits paddle
void Collision::handleBallPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse the x velocity to bounce the ball off the paddle
    ball.reverseXVelocity();
}

// Handle collision response when ball hits brick
void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse the y velocity to bounce the ball off the brick
    ball.reverseYVelocity();
    
    // Destroy the brick
    brick.destroy();
}

// Detect collision between ball and screen boundaries
bool Collision::detectScreenBoundaries(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position and radius
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 5.0f; // Assuming ball radius is 5.0f
    
    // Check collision with left and right boundaries
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= screenWidth) {
        return true;
    }
    
    // Check collision with top and bottom boundaries
    if (ball_y - ball_radius <= 0 || ball_y + ball_radius >= screenHeight) {
        return true;
    }
    
    return false;
}

// Handle collision response when ball hits screen boundaries
void Collision::handleScreenBoundaryCollision(Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position and radius
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 5.0f; // Assuming ball radius is 5.0f
    
    // Check collision with left and right boundaries
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= screenWidth) {
        ball.reverseXVelocity();
    }
    
    // Check collision with top and bottom boundaries
    if (ball_y - ball_radius <= 0 || ball_y + ball_radius >= screenHeight) {
        ball.reverseYVelocity();
    }
}