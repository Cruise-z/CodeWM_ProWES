#include "Collision.h"
#include <cmath>

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their positions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision is detected
 * @return false if no collision is detected
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Define collision thresholds
    const double ballRadius = 5.0;  // Assuming ball radius is 5 units
    const double paddleWidth = paddlePos.first;  // This needs to be properly defined
    const double paddleHeight = paddlePos.second;  // This needs to be properly defined
    
    // Simplified collision detection: check if ball center is within paddle bounds
    // Note: This is a simplified version. In a full implementation, we'd need to pass
    // the actual dimensions of the paddle and ball.
    double ballX = ballPos.first;
    double ballY = ballPos.second;
    double paddleX = paddlePos.first;
    double paddleY = paddlePos.second;
    
    // Simple AABB collision detection
    return (ballX + ballRadius > paddleX && 
            ballX - ballRadius < paddleX + paddleWidth &&
            ballY + ballRadius > paddleY && 
            ballY - ballRadius < paddleY + paddleHeight);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision is detected
 * @return false if no collision is detected
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Define collision thresholds
    const double ballRadius = 5.0;  // Assuming ball radius is 5 units
    const double brickWidth = 50.0;   // Default brick width
    const double brickHeight = 20.0;  // Default brick height
    
    // Simplified collision detection: check if ball center is within brick bounds
    double ballX = ballPos.first;
    double ballY = ballPos.second;
    double brickX = brickPos.first;
    double brickY = brickPos.second;
    
    // Simple AABB collision detection
    return (ballX + ballRadius > brickX && 
            ballX - ballRadius < brickX + brickWidth &&
            ballY + ballRadius > brickY && 
            ballY - ballRadius < brickY + brickHeight);
}