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
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballDx = ball.getDx();
    float ballDy = ball.getDy();
    
    // Get paddle position and dimensions
    float paddleX = paddle.getX();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = 20.0f; // Assuming fixed height based on header
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x position is within paddle's x range
    bool xCollision = (ballX >= paddleX && ballX <= paddleX + paddleWidth);
    
    // Check if ball's y position is within paddle's y range
    // We'll consider collision if ball hits top of paddle
    bool yCollision = (ballY >= 0.0f && ballY <= paddleHeight);
    
    // Return true if both x and y collisions occur
    return xCollision && yCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming fixed radius based on typical game design
    
    // Get brick position and dimensions
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x position is within brick's x range
    bool xCollision = (ballX + ballRadius >= brickX && ballX - ballRadius <= brickX + brickWidth);
    
    // Check if ball's y position is within brick's y range
    bool yCollision = (ballY + ballRadius >= brickY && ballY - ballRadius <= brickY + brickHeight);
    
    // Return true if both x and y collisions occur
    return xCollision && yCollision;
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming fixed radius based on typical game design
    
    // Check collision with left and right walls
    bool leftWallCollision = (ballX - ballRadius <= 0.0f);
    bool rightWallCollision = (ballX + ballRadius >= screenWidth);
    
    // Check collision with top and bottom walls
    bool topWallCollision = (ballY - ballRadius <= 0.0f);
    bool bottomWallCollision = (ballY + ballRadius >= screenHeight);
    
    // Return true if collision with any wall occurs
    return leftWallCollision || rightWallCollision || topWallCollision || bottomWallCollision;
}