#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontalCollision = (ballX + ballRadius >= paddleX) && 
                               (ballX - ballRadius <= paddleX + paddleWidth);
    
    // Check if ball is within paddle's vertical bounds
    bool verticalCollision = (ballY + ballRadius >= paddleY) && 
                             (ballY - ballRadius <= paddleY + paddleHeight);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick positions and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontalCollision = (ballX + ballRadius >= brickX) && 
                               (ballX - ballRadius <= brickX + brickWidth);
    
    // Check if ball is within brick's vertical bounds
    bool verticalCollision = (ballY + ballRadius >= brickY) && 
                             (ballY - ballRadius <= brickY + brickHeight);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position and radius
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Check collision with left or right walls
    bool horizontalCollision = (ballX - ballRadius <= 0) || (ballX + ballRadius >= screenWidth);
    
    // Check collision with top or bottom walls
    bool verticalCollision = (ballY - ballRadius <= 0) || (ballY + ballRadius >= screenHeight);
    
    // Return true if collision with any wall occurs
    return horizontalCollision || verticalCollision;
}