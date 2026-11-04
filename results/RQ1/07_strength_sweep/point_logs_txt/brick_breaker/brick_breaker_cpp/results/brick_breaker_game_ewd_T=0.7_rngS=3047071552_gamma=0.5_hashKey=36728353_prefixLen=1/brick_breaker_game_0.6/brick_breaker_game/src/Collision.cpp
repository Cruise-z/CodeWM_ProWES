#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their
 * positions and dimensions.
 * 
 * @param ball Reference to the game ball
 * @param paddle Reference to the game paddle
 * @return bool True if collision occurred, false otherwise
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
    float closestX = ballX < paddleX ? paddleX : (ballX > paddleX + paddleWidth ? paddleX + paddleWidth : ballX);
    float closestY = ballY < paddleY ? paddleY : (ballY > paddleY + paddleHeight ? paddleY + paddleHeight : ballY);
    
    // Calculate distance between ball center and closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their
 * positions and dimensions.
 * 
 * @param ball Reference to the game ball
 * @param brick Reference to the game brick
 * @return bool True if collision occurred, false otherwise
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
    
    // Check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    float closestX = ballX < brickX ? brickX : (ballX > brickX + brickWidth ? brickX + brickWidth : ballX);
    float closestY = ballY < brickY ? brickY : (ballY > brickY + brickHeight ? brickY + brickHeight : ballY);
    
    // Calculate distance between ball center and closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the game boundaries
 * (top, bottom, left, right walls).
 * 
 * @param ball Reference to the game ball
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return bool True if collision with wall occurred, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Check collision with left and right walls
    if (ballX - ballRadius <= 0 || ballX + ballRadius >= screenWidth) {
        return true;
    }
    
    // Check collision with top and bottom walls
    if (ballY - ballRadius <= 0 || ballY + ballRadius >= screenHeight) {
        return true;
    }
    
    return false;
}