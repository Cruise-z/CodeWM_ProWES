#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Define static constant
const float Collision::kCollisionThreshold = 10.0f;

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x + kCollisionThreshold > paddle_x - paddle_width / 2.0f) &&
           (ball_x - kCollisionThreshold < paddle_x + paddle_width / 2.0f) &&
           (ball_y + kCollisionThreshold > paddle_y - paddle_height / 2.0f) &&
           (ball_y - kCollisionThreshold < paddle_y + paddle_height / 2.0f);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x + kCollisionThreshold > brick_x - brick_width / 2.0f) &&
           (ball_x - kCollisionThreshold < brick_x + brick_width / 2.0f) &&
           (ball_y + kCollisionThreshold > brick_y - brick_height / 2.0f) &&
           (ball_y - kCollisionThreshold < brick_y + brick_height / 2.0f);
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float window_height) const {
    float ball_y = ball.getY();
    
    // Check collision with top or bottom walls
    return (ball_y - kCollisionThreshold <= 0.0f) || 
           (ball_y + kCollisionThreshold >= window_height);
}