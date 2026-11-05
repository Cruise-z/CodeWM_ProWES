#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Define static constant
const float Collision::kCollisionThreshold = 5.0f;

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getVelocityX() > 0 ? ball.getVelocityX() : -ball.getVelocityX(); // Using velocity as proxy for radius
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x + ball_radius >= paddle_x - paddle_width / 2 &&
            ball_x - ball_radius <= paddle_x + paddle_width / 2 &&
            ball_y + ball_radius >= paddle_y - paddle_height / 2 &&
            ball_y - ball_radius <= paddle_y + paddle_height / 2);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getVelocityX() > 0 ? ball.getVelocityX() : -ball.getVelocityX(); // Using velocity as proxy for radius
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x + ball_radius >= brick_x - brick_width / 2 &&
            ball_x - ball_radius <= brick_x + brick_width / 2 &&
            ball_y + ball_radius >= brick_y - brick_height / 2 &&
            ball_y - ball_radius <= brick_y + brick_height / 2);
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float window_width, float window_height) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getVelocityX() > 0 ? ball.getVelocityX() : -ball.getVelocityX(); // Using velocity as proxy for radius
    
    // Check collision with window boundaries
    return (ball_x - ball_radius <= 0 || 
            ball_x + ball_radius >= window_width ||
            ball_y - ball_radius <= 0 || 
            ball_y + ball_radius >= window_height);
}