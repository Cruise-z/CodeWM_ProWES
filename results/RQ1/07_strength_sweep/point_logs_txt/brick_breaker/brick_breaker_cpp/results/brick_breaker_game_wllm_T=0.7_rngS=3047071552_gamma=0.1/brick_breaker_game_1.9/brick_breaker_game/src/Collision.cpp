#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Default values initialization
const float Collision::kCollisionThreshold = 5.0f;

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle boundaries
    float ball_left = ball.getX() - 10;  // Assuming ball radius is 10
    float ball_right = ball.getX() + 10;
    float ball_top = ball.getY() - 10;
    float ball_bottom = ball.getY() + 10;
    
    float paddle_left = paddle.getX();
    float paddle_right = paddle.getX() + paddle.getWidth();
    float paddle_top = paddle.getY();
    float paddle_bottom = paddle.getY() + paddle.getHeight();
    
    // Check if rectangles overlap
    return ball_right > paddle_left &&
           ball_left < paddle_right &&
           ball_bottom > paddle_top &&
           ball_top < paddle_bottom;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick boundaries
    float ball_left = ball.getX() - 10;  // Assuming ball radius is 10
    float ball_right = ball.getX() + 10;
    float ball_top = ball.getY() - 10;
    float ball_bottom = ball.getY() + 10;
    
    float brick_left = brick.getX();
    float brick_right = brick.getX() + brick.getWidth();
    float brick_top = brick.getY();
    float brick_bottom = brick.getY() + brick.getHeight();
    
    // Check if rectangles overlap
    return ball_right > brick_left &&
           ball_left < brick_right &&
           ball_bottom > brick_top &&
           ball_top < brick_bottom;
}

// Detect collision with walls
bool Collision::detectWallCollision(const Ball& ball, float window_width, float window_height) const {
    // Check if ball hits any wall
    return ball.getX() <= 0 || 
           ball.getX() >= window_width ||
           ball.getY() <= 0 ||
           ball.getY() >= window_height;
}