#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object
 */
Collision::Collision() = default;

/**
 * @brief Destroy the Collision object
 */
Collision::~Collision() = default;

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle and returns true if a collision occurs.
 * 
 * @param ball The ball object to check collision with
 * @param paddle The paddle object to check collision with
 * @return true if collision detected between ball and paddle
 * @return false if no collision detected between ball and paddle
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Get paddle position and dimensions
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
    
    return horizontalCollision && verticalCollision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick and returns true if a collision occurs.
 * 
 * @param ball The ball object to check collision with
 * @param brick The brick object to check collision with
 * @return true if collision detected between ball and brick
 * @return false if no collision detected between ball and brick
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
    
    return horizontalCollision && verticalCollision;
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the game boundaries (walls) and returns true if a collision occurs.
 * 
 * @param ball The ball object to check collision with
 * @param screenWidth The width of the game screen
 * @param screenHeight The height of the game screen
 * @return true if collision detected with walls
 * @return false if no collision detected with walls
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Check collision with left and right walls
    bool leftWallCollision = (ballX - ballRadius <= 0);
    bool rightWallCollision = (ballX + ballRadius >= screenWidth);
    
    // Check collision with top and bottom walls
    bool topWallCollision = (ballY - ballRadius <= 0);
    bool bottomWallCollision = (ballY + ballRadius >= screenHeight);
    
    return leftWallCollision || rightWallCollision || topWallCollision || bottomWallCollision;
}