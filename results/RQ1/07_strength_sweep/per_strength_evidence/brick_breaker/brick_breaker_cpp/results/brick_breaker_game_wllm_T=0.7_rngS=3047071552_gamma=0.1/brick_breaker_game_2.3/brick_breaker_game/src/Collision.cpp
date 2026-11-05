#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Define static constants
const float Collision::kCollisionThreshold = 10.0f;

// Constructor implementation
Collision::Collision() {
    // Initialize the collision detector with default parameters
}

// Destructor implementation
Collision::~Collision() {
    // No dynamic memory allocation, so nothing to clean up
}

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle boundaries
    float ball_left = ball.getX() - Ball::kRadius;
    float ball_right = ball.getX() + Ball::kRadius;
    float ball_top = ball.getY() - Ball::kRadius;
    float ball_bottom = ball.getY() + Ball::kRadius;
    
    float paddle_left = paddle.getLeftEdge();
    float paddle_right = paddle.getRightEdge();
    float paddle_top = paddle.getTopEdge();
    float paddle_bottom = paddle.getBottomEdge();
    
    // Check if rectangles overlap
    return ball_right > paddle_left && 
           ball_left < paddle_right && 
           ball_bottom > paddle_top && 
           ball_top < paddle_bottom;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick boundaries
    float ball_left = ball.getX() - Ball::kRadius;
    float ball_right = ball.getX() + Ball::kRadius;
    float ball_top = ball.getY() - Ball::kRadius;
    float ball_bottom = ball.getY() + Ball::kRadius;
    
    float brick_left = brick.getLeftEdge();
    float brick_right = brick.getRightEdge();
    float brick_top = brick.getTopEdge();
    float brick_bottom = brick.getBottomEdge();
    
    // Check if rectangles overlap
    return ball_right > brick_left && 
           ball_left < brick_right && 
           ball_bottom > brick_top && 
           ball_top < brick_bottom;
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float window_width, float window_height) const {
    // Check collision with left or right walls
    if (ball.getX() - Ball::kRadius <= 0 || ball.getX() + Ball::kRadius >= window_width) {
        return true;
    }
    
    // Check collision with top wall
    if (ball.getY() - Ball::kRadius <= 0) {
        return true;
    }
    
    // Check collision with bottom wall (game over condition)
    if (ball.getY() + Ball::kRadius >= window_height) {
        return true;
    }
    
    return false;
}