/*
 * Collision.cpp
 *
 * Implementation file for the Collision class which handles collision detection between game objects.
 * This file contains the logic to detect collisions between the ball and other game elements.
 */

#include "Collision.h"

/**
 * @brief Detect collision between the ball and the paddle.
 *
 * Checks if the ball has collided with the paddle based on their positions and dimensions.
 *
 * @param ball Reference to the Ball object
 * @param paddle Reference to the Paddle object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball coordinates
    float ballLeft = ball.getX();
    float ballRight = ball.getX() + 1.0f;  // Assuming ball size is 1 unit wide
    float ballTop = ball.getY();
    float ballBottom = ball.getY() + 1.0f;  // Assuming ball size is 1 unit tall
    
    // Get paddle coordinates
    float paddleLeft = paddle.getX();
    float paddleRight = paddle.getX() + paddle.getWidth();
    float paddleTop = paddle.getY();
    float paddleBottom = paddle.getY() + paddle.getHeight();
    
    // Check if rectangles overlap
    return ballRight > paddleLeft &&
           ballLeft < paddleRight &&
           ballBottom > paddleTop &&
           ballTop < paddleBottom;
}

/**
 * @brief Detect collision between the ball and a brick.
 *
 * Checks if the ball has collided with a brick based on their positions and dimensions.
 *
 * @param ball Reference to the Ball object
 * @param brick Reference to the Brick object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball coordinates
    float ballLeft = ball.getX();
    float ballRight = ball.getX() + 1.0f;  // Assuming ball size is 1 unit wide
    float ballTop = ball.getY();
    float ballBottom = ball.getY() + 1.0f;  // Assuming ball size is 1 unit tall
    
    // Get brick coordinates
    float brickLeft = brick.getX();
    float brickRight = brick.getX() + 1.0f;  // Assuming brick size is 1 unit wide
    float brickTop = brick.getY();
    float brickBottom = brick.getY() + 1.0f;  // Assuming brick size is 1 unit tall
    
    // Check if rectangles overlap
    return ballRight > brickLeft &&
           ballLeft < brickRight &&
           ballBottom > brickTop &&
           ballTop < brickBottom;
}