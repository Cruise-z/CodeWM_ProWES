#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball instance
 * @param paddle Reference to the paddle instance
 * @return true if collision occurs, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Get paddle position and dimensions
    float paddleLeft = paddle.getLeftEdge();
    float paddleRight = paddle.getRightEdge();
    float paddleTop = paddle.getTopEdge();
    float paddleBottom = paddle.getBottomEdge();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontalCollision = (ballX + ballRadius >= paddleLeft) && 
                               (ballX - ballRadius <= paddleRight);
    
    // Check if ball is within paddle's vertical bounds
    bool verticalCollision = (ballY + ballRadius >= paddleTop) && 
                             (ballY - ballRadius <= paddleBottom);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball instance
 * @param brick Reference to the brick instance
 * @return true if collision occurs, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Get brick position and dimensions
    float brickLeft = brick.getX();
    float brickRight = brick.getX() + brick.getWidth();
    float brickTop = brick.getY();
    float brickBottom = brick.getY() + brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontalCollision = (ballX + ballRadius >= brickLeft) && 
                               (ballX - ballRadius <= brickRight);
    
    // Check if ball is within brick's vertical bounds
    bool verticalCollision = (ballY + ballRadius >= brickTop) && 
                             (ballY - ballRadius <= brickBottom);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}

/**
 * @brief Detect collision between ball and game boundaries
 * 
 * Checks if the ball has collided with the game boundaries (top, bottom, left, right).
 * 
 * @param ball Reference to the ball instance
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return true if collision with boundary occurs, false otherwise
 */
bool Collision::detectBoundary(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Check collision with boundaries
    bool leftCollision = (ballX - ballRadius <= 0);
    bool rightCollision = (ballX + ballRadius >= screenWidth);
    bool topCollision = (ballY - ballRadius <= 0);
    bool bottomCollision = (ballY + ballRadius >= screenHeight);
    
    // Return true if collision with any boundary occurs
    return leftCollision || rightCollision || topCollision || bottomCollision;
}