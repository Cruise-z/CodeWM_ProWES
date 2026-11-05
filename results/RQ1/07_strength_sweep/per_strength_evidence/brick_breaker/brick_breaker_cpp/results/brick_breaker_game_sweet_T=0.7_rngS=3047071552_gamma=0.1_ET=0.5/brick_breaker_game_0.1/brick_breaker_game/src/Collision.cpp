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
 * @return false if no collision detected
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    float ballLeft = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ballRight = ball.getX() + 10.0f;
    float ballTop = ball.getY() - 10.0f;   // Assuming ball radius is 10
    float ballBottom = ball.getY() + 10.0f;
    
    float paddleLeft = paddle.getX() - paddle.getWidth() / 2.0f;
    float paddleRight = paddle.getX() + paddle.getWidth() / 2.0f;
    float paddleTop = 580.0f;  // Assuming paddle is at bottom of screen
    float paddleBottom = 580.0f + paddle.getHeight();
    
    return ballRight > paddleLeft && 
           ballLeft < paddleRight && 
           ballBottom > paddleTop && 
           ballTop < paddleBottom;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick and returns true if a collision occurs.
 * 
 * @param ball The ball object to check collision with
 * @param brick The brick object to check collision with
 * @return true if collision detected between ball and brick
 * @return false if no collision detected
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Simple axis-aligned bounding box collision detection
    float ballLeft = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ballRight = ball.getX() + 10.0f;
    float ballTop = ball.getY() - 10.0f;   // Assuming ball radius is 10
    float ballBottom = ball.getY() + 10.0f;
    
    float brickLeft = brick.getX() - brick.getWidth() / 2.0f;
    float brickRight = brick.getX() + brick.getWidth() / 2.0f;
    float brickTop = brick.getY() - brick.getHeight() / 2.0f;
    float brickBottom = brick.getY() + brick.getHeight() / 2.0f;
    
    return ballRight > brickLeft && 
           ballLeft < brickRight && 
           ballBottom > brickTop && 
           ballTop < brickBottom;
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
 * @return false if no collision detected
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Check left and right walls
    if (ball.getX() <= 10.0f || ball.getX() >= screenWidth - 10.0f) {
        return true;
    }
    
    // Check top wall
    if (ball.getY() <= 10.0f) {
        return true;
    }
    
    // Check bottom wall (game over condition)
    if (ball.getY() >= screenHeight - 10.0f) {
        return true;
    }
    
    return false;
}