/*
 * Implementation of the Collision class for the Pong game.
 * This file contains the implementation of all Collision member functions.
 */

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
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision occurs, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle boundaries
    bool horizontalCollision = (ballX + ballRadius >= paddleX) && 
                               (ballX - ballRadius <= paddleX + paddleWidth);
    
    bool verticalCollision = (ballY + ballRadius >= paddleY) && 
                             (ballY - ballRadius <= paddleY + paddleHeight);
    
    return horizontalCollision && verticalCollision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision occurs, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick boundaries
    bool horizontalCollision = (ballX + ballRadius >= brickX) && 
                               (ballX - ballRadius <= brickX + brickWidth);
    
    bool verticalCollision = (ballY + ballRadius >= brickY) && 
                             (ballY - ballRadius <= brickY + brickHeight);
    
    return horizontalCollision && verticalCollision;
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the left, right, or top/bottom walls
 * based on the ball's position and the game boundaries.
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return true if collision with wall occurs, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Check collision with left, right, top, or bottom walls
    return (ballX <= ballRadius) || 
           (ballX >= screenWidth - ballRadius) ||
           (ballY <= ballRadius) ||
           (ballY >= screenHeight - ballRadius);
}