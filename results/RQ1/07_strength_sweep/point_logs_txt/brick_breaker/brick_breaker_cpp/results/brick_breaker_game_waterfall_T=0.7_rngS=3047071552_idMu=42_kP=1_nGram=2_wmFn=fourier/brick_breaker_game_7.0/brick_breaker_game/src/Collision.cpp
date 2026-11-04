#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions and dimensions
    float ball_left = ball.getX();
    float ball_right = ball.getX() + 10.0f; // Assuming ball width is 10
    float ball_top = ball.getY();
    float ball_bottom = ball.getY() + 10.0f; // Assuming ball height is 10
    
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

bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) const {
    // Get ball and brick positions and dimensions
    float ball_left = ball.getX();
    float ball_right = ball.getX() + 10.0f; // Assuming ball width is 10
    float ball_top = ball.getY();
    float ball_bottom = ball.getY() + 10.0f; // Assuming ball height is 10
    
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

bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    float ball_left = ball.getX();
    float ball_right = ball.getX() + 10.0f; // Assuming ball width is 10
    float ball_top = ball.getY();
    float ball_bottom = ball.getY() + 10.0f; // Assuming ball height is 10
    
    // Check collision with left, right, and top walls
    return ball_left <= 0 || 
           ball_right >= screenWidth || 
           ball_top <= 0;
}

void Collision::handleBallPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse Y velocity when hitting paddle
    ball.reverseYVelocity();
}

void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse Y velocity when hitting brick
    ball.reverseYVelocity();
    // Destroy the brick
    brick.destroy();
}

void Collision::handleWallCollision(Ball& ball, float screenWidth, float screenHeight) const {
    float ball_left = ball.getX();
    float ball_right = ball.getX() + 10.0f; // Assuming ball width is 10
    float ball_top = ball.getY();
    float ball_bottom = ball.getY() + 10.0f; // Assuming ball height is 10
    
    // Handle collision with left and right walls
    if (ball_left <= 0 || ball_right >= screenWidth) {
        ball.reverseXVelocity();
    }
    
    // Handle collision with top wall
    if (ball_top <= 0) {
        ball.reverseYVelocity();
    }
}