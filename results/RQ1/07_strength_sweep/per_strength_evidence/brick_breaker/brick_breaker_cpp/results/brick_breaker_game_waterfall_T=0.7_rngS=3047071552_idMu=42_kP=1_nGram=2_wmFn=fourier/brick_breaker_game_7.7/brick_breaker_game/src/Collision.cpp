#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    float ball_left = ball.getX() - 5.0f;  // Assuming ball radius is 5
    float ball_right = ball.getX() + 5.0f;
    float ball_top = ball.getY() - 5.0f;   // Assuming ball radius is 5
    float ball_bottom = ball.getY() + 5.0f;
    
    float paddle_left = paddle.getX();
    float paddle_right = paddle.getX() + paddle.getWidth();
    float paddle_top = paddle.getY();
    float paddle_bottom = paddle.getY() + paddle.getHeight();
    
    return ball_right > paddle_left && 
           ball_left < paddle_right && 
           ball_bottom > paddle_top && 
           ball_top < paddle_bottom;
}

bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) const {
    float ball_left = ball.getX() - 5.0f;  // Assuming ball radius is 5
    float ball_right = ball.getX() + 5.0f;
    float ball_top = ball.getY() - 5.0f;   // Assuming ball radius is 5
    float ball_bottom = ball.getY() + 5.0f;
    
    float brick_left = brick.getX();
    float brick_right = brick.getX() + brick.getWidth();
    float brick_top = brick.getY();
    float brick_bottom = brick.getY() + brick.getHeight();
    
    return ball_right > brick_left && 
           ball_left < brick_right && 
           ball_bottom > brick_top && 
           ball_top < brick_bottom;
}

bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    float ball_left = ball.getX() - 5.0f;  // Assuming ball radius is 5
    float ball_right = ball.getX() + 5.0f;
    float ball_top = ball.getY() - 5.0f;   // Assuming ball radius is 5
    float ball_bottom = ball.getY() + 5.0f;
    
    return ball_left <= 0 || 
           ball_right >= screenWidth || 
           ball_top <= 0;
}

void Collision::handleBallPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse Y velocity when hitting paddle
    ball.reverseYVelocity();
    
    // Optional: Add some angle variation based on where ball hits paddle
    float hit_pos = (ball.getX() - paddle.getX()) / paddle.getWidth();
    float bounce_angle = (hit_pos - 0.5f) * 1.0f; // Adjust the multiplier for more/less angle variation
    float new_velocity_x = bounce_angle * 3.0f; // Adjust the multiplier for more/less horizontal speed
    
    ball.setVelocity(new_velocity_x, ball.getVelocityY());
}

void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse Y velocity when hitting brick
    ball.reverseYVelocity();
    
    // Destroy the brick
    brick.destroy();
}

void Collision::handleWallCollision(Ball& ball, float screenWidth, float screenHeight) const {
    float ball_left = ball.getX() - 5.0f;  // Assuming ball radius is 5
    float ball_right = ball.getX() + 5.0f;
    float ball_top = ball.getY() - 5.0f;   // Assuming ball radius is 5
    float ball_bottom = ball.getY() + 5.0f;
    
    // Wall collision handling
    if (ball_left <= 0 || ball_right >= screenWidth) {
        ball.reverseXVelocity();
    }
    
    if (ball_top <= 0) {
        ball.reverseYVelocity();
    }
}