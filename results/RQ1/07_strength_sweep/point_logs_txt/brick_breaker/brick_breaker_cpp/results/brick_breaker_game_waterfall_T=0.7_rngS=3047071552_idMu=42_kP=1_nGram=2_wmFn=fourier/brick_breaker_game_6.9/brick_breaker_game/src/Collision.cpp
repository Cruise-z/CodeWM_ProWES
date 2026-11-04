#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions and dimensions
    float ball_left = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ball_right = ball.getX() + 10.0f;
    float ball_top = ball.getY() - 10.0f;   // Assuming ball radius is 10
    float ball_bottom = ball.getY() + 10.0f;
    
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
    float ball_left = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ball_right = ball.getX() + 10.0f;
    float ball_top = ball.getY() - 10.0f;   // Assuming ball radius is 10
    float ball_bottom = ball.getY() + 10.0f;
    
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
    // Get ball position
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    
    // Check collision with left or right walls
    if (ball_x <= 10.0f || ball_x >= screenWidth - 10.0f) {
        return true;
    }
    
    // Check collision with top wall (ceiling)
    if (ball_y <= 10.0f) {
        return true;
    }
    
    // No wall collision
    return false;
}

void Collision::handleBallPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse Y velocity when hitting paddle (bounce upward)
    ball.reverseYVelocity();
    
    // Optional: Add some horizontal movement based on where ball hits paddle
    float ball_center = ball.getX();
    float paddle_center = paddle.getX() + paddle.getWidth() / 2.0f;
    
    // Calculate difference from center
    float diff = ball_center - paddle_center;
    
    // Adjust X velocity based on where ball hits paddle
    // This makes the bounce angle depend on hit position
    ball.setVelocity(diff * 0.1f, ball.getVelocityY());
}

void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) const {
    // Mark brick as destroyed
    brick.destroy();
    
    // Reverse Y velocity when hitting brick (bounce upward)
    ball.reverseYVelocity();
}

void Collision::handleWallCollision(Ball& ball, float screenWidth, float screenHeight) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float vel_x = ball.getVelocityX();
    float vel_y = ball.getVelocityY();
    
    // Handle left/right wall collisions
    if (ball_x <= 10.0f || ball_x >= screenWidth - 10.0f) {
        ball.reverseXVelocity();
    }
    
    // Handle top wall collision (ceiling)
    if (ball_y <= 10.0f) {
        ball.reverseYVelocity();
    }
}