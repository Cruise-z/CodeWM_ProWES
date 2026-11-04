/*
 * Collision.cpp
 *
 * Implementation of the Collision class that handles collision detection.
 * This file implements the logic for detecting collisions between game entities
 * such as the ball and paddle, or ball and bricks.
 */

#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * Construct a new Collision object.
 */
Collision::Collision() {}

/**
 * Detect collision between ball and paddle.
 *
 * Checks if the ball and paddle overlap based on their positions and dimensions.
 *
 * @param ball Reference to the Ball object
 * @param paddle Reference to the Paddle object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getSpeed() / 2.0f; // Simplified radius assumption
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX + ballRadius > paddleX &&
            ballX - ballRadius < paddleX + paddleWidth &&
            ballY + ballRadius > paddleY &&
            ballY - ballRadius < paddleY + paddleHeight);
}

/**
 * Detect collision between ball and brick.
 *
 * Checks if the ball and brick overlap based on their positions and dimensions.
 *
 * @param ball Reference to the Ball object
 * @param brick Reference to the Brick object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Only check collision if brick is not destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball and brick properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getSpeed() / 2.0f; // Simplified radius assumption
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX + ballRadius > brickX &&
            ballX - ballRadius < brickX + brickWidth &&
            ballY + ballRadius > brickY &&
            ballY - ballRadius < brickY + brickHeight);
}

/**
 * Detect collision between ball and wall boundaries.
 *
 * Checks if the ball has hit any of the game's boundary walls.
 *
 * @param ball Reference to the Ball object
 * @param width Width of the game area
 * @param height Height of the game area
 * @return bool True if collision with wall detected, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float width, float height) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getSpeed() / 2.0f; // Simplified radius assumption
    
    // Check collision with left and right walls
    if (ballX - ballRadius <= 0 || ballX + ballRadius >= width) {
        return true;
    }
    
    // Check collision with top and bottom walls
    if (ballY - ballRadius <= 0 || ballY + ballRadius >= height) {
        return true;
    }
    
    return false;
}