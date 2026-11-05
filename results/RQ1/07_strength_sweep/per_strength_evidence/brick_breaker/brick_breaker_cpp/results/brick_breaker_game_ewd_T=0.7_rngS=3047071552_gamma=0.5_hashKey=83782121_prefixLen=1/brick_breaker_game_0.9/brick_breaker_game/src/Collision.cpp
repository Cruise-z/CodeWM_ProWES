#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle and returns true if so.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Get paddle properties
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closestX = std::max(paddleX, std::min(ballX, paddleX + paddleWidth));
    float closestY = std::max(paddleY, std::min(ballY, paddleY + paddleHeight));
    
    // Calculate distance between ball center and closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    
    // Calculate distance squared
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick and returns true if so.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Get brick properties
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    float closestX = std::max(brickX, std::min(ballX, brickX + brickWidth));
    float closestY = std::max(brickY, std::min(ballY, brickY + brickHeight));
    
    // Calculate distance between ball center and closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    
    // Calculate distance squared
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with any wall boundaries.
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return bool True if collision with wall detected, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Check collision with left or right walls
    if (ballX <= ballRadius || ballX >= screenWidth - ballRadius) {
        return true;
    }
    
    // Check collision with top wall
    if (ballY <= ballRadius) {
        return true;
    }
    
    // No collision with walls
    return false;
}