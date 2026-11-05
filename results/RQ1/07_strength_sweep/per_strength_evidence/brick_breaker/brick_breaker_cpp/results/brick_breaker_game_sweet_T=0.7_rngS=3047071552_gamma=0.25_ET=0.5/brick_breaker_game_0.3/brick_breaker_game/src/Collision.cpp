#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() {
}

// Destructor implementation
Collision::~Collision() {
}

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions and dimensions
    float ball_left = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ball_right = ball.getX() + 10.0f;
    float ball_top = ball.getY() - 10.0f;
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

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick positions and dimensions
    float ball_left = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ball_right = ball.getX() + 10.0f;
    float ball_top = ball.getY() - 10.0f;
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

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    
    // Check collision with left, right, and top walls (bottom wall is where game ends)
    return ball_x <= 10.0f ||  // Left wall
           ball_x >= screenWidth - 10.0f ||  // Right wall
           ball_y <= 10.0f;  // Top wall
}

// Handle collision response between ball and paddle
void Collision::handlePaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse vertical velocity to bounce the ball upward
    ball.reverseYVelocity();
    
    // Optionally adjust horizontal velocity based on where the ball hit the paddle
    float ball_center = ball.getX();
    float paddle_center = paddle.getX() + paddle.getWidth() / 2.0f;
    
    // Calculate the offset from center (-1.0 to 1.0)
    float offset = (ball_center - paddle_center) / (paddle.getWidth() / 2.0f);
    
    // Adjust horizontal velocity based on where the ball hits the paddle
    ball.setVelocity(offset * 3.0f, ball.getVelocityY());
}

// Handle collision response between ball and brick
void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse vertical velocity to bounce the ball
    ball.reverseYVelocity();
    
    // Mark brick as destroyed
    brick.destroy();
}

// Handle collision response between ball and walls
void Collision::handleWallCollision(Ball& ball, float screenWidth, float screenHeight) const {
    // Get current ball position and velocity
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float vel_x = ball.getVelocityX();
    float vel_y = ball.getVelocityY();
    
    // Check which wall was hit and reverse appropriate velocity
    if (ball_x <= 10.0f || ball_x >= screenWidth - 10.0f) {
        // Hit left or right wall - reverse horizontal velocity
        ball.reverseXVelocity();
    }
    
    if (ball_y <= 10.0f) {
        // Hit top wall - reverse vertical velocity
        ball.reverseYVelocity();
    }
}