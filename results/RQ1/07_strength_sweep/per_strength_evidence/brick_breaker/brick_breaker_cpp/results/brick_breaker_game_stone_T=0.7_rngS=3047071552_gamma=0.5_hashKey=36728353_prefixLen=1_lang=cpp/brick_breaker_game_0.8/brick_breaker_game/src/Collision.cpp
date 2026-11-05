#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object
 * 
 * Initializes the collision detector with default settings.
 */
Collision::Collision() = default;

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle and returns
 * true if a collision is detected.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle's bounds
    return (ballX + ballRadius >= paddleX && 
            ballX - ballRadius <= paddleX + paddleWidth &&
            ballY + ballRadius >= paddleY && 
            ballY - ballRadius <= paddleY + paddleHeight);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick and returns
 * true if a collision is detected.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    if (brick.isDestroyed()) {
        return false; // Don't detect collision with destroyed bricks
    }
    
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick's bounds
    return (ballX + ballRadius >= brickX && 
            ballX - ballRadius <= brickX + brickWidth &&
            ballY + ballRadius >= brickY && 
            ballY - ballRadius <= brickY + brickHeight);
}

/**
 * @brief Detect boundary collision for the ball
 * 
 * Checks if the ball has hit any of the game boundaries
 * (top, bottom, left, right) and returns true if a boundary
 * collision is detected.
 * 
 * @param ball Reference to the ball object
 * @return bool True if boundary collision detected, false otherwise
 */
bool Collision::detectBoundary(const Ball& ball) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10
    
    // Screen dimensions (assumed to be 800x600)
    const float screenWidth = 800.0f;
    const float screenHeight = 600.0f;
    
    // Check if ball hits any boundary
    return (ballX - ballRadius <= 0 || // Left boundary
            ballX + ballRadius >= screenWidth || // Right boundary
            ballY - ballRadius <= 0 || // Top boundary
            ballY + ballRadius >= screenHeight); // Bottom boundary
}