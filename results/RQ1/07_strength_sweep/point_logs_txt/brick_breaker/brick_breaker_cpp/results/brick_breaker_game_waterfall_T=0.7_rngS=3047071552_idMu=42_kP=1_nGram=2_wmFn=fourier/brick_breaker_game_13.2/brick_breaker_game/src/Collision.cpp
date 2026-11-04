/*
 * Collision.cpp
 *
 * Implementation of the Collision class that handles collision detection.
 * This file contains the logic to detect collisions between different game
 * entities such as the ball and paddle, or ball and bricks.
 */

#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between a ball and a paddle.
 *
 * Checks if the ball has collided with the paddle based on their
 * positions and dimensions.
 *
 * @param ball Reference to the Ball object
 * @param paddle Reference to the Paddle object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 5.0f; // Assuming ball radius is 5.0f for collision detection
    
    // Get paddle properties
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX + ballRadius >= paddleX &&
            ballX - ballRadius <= paddleX + paddleWidth &&
            ballY + ballRadius >= paddleY &&
            ballY - ballRadius <= paddleY + paddleHeight);
}

/**
 * @brief Detect collision between a ball and a brick.
 *
 * Checks if the ball has collided with a brick based on their
 * positions and dimensions.
 *
 * @param ball Reference to the Ball object
 * @param brick Reference to the Brick object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 5.0f; // Assuming ball radius is 5.0f for collision detection
    
    // Get brick properties
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX + ballRadius >= brickX &&
            ballX - ballRadius <= brickX + brickWidth &&
            ballY + ballRadius >= brickY &&
            ballY - ballRadius <= brickY + brickHeight);
}

/**
 * @brief Detect collision between two bricks.
 *
 * Checks if two bricks have collided based on their positions and dimensions.
 *
 * @param brick1 First brick reference
 * @param brick2 Second brick reference
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    // Skip collision check if either brick is destroyed
    if (brick1.isDestroyed() || brick2.isDestroyed()) {
        return false;
    }
    
    // Get brick1 properties
    float brick1X = brick1.getX();
    float brick1Y = brick1.getY();
    float brick1Width = brick1.getWidth();
    float brick1Height = brick1.getHeight();
    
    // Get brick2 properties
    float brick2X = brick2.getX();
    float brick2Y = brick2.getY();
    float brick2Width = brick2.getWidth();
    float brick2Height = brick2.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (brick1X + brick1Width >= brick2X &&
            brick1X <= brick2X + brick2Width &&
            brick1Y + brick1Height >= brick2Y &&
            brick1Y <= brick2Y + brick2Height);
}