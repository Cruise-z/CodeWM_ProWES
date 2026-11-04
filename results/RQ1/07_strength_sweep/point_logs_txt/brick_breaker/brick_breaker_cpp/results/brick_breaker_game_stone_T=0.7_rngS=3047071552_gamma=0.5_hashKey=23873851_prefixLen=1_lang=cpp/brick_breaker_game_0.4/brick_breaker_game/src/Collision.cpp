#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Define static constants
const float Collision::kCollisionThreshold = 10.0f;

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle boundaries
    float ball_left = ball.getX() - ball.kRadius;
    float ball_right = ball.getX() + ball.kRadius;
    float ball_top = ball.getY() - ball.kRadius;
    float ball_bottom = ball.getY() + ball.kRadius;
    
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
    float ball_left = ball.getX() - ball.kRadius;
    float ball_right = ball.getX() + ball.kRadius;
    float ball_top = ball.getY() - ball.kRadius;
    float ball_bottom = ball.getY() + ball.kRadius;
    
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
bool Collision::detectWallCollision(const Ball& ball) const {
    // Check if ball hits left or right walls
    if (ball.getX() - ball.kRadius <= 0 || ball.getX() + ball.kRadius >= 800) {
        return true;
    }
    
    // Check if ball hits top wall
    if (ball.getY() - ball.kRadius <= 0) {
        return true;
    }
    
    // Ball didn't hit any wall
    return false;
}