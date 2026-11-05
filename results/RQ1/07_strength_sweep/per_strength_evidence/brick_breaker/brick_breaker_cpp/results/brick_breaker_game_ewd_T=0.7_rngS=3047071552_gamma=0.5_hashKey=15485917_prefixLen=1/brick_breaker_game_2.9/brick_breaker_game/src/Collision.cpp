/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Collision.h"

/**
 * @brief Construct a new Collision object
 * 
 * Initializes the collision handler with default settings.
 */
Collision::Collision() {}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with the given brick.
 * 
 * @param ball The ball object to check collision for
 * @param brick The brick object to check collision with
 * @return bool True if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // If brick is destroyed, no collision possible
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball and brick positions and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballDx = ball.getDx();
    float ballDy = ball.getDy();
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's bounds overlap with brick's bounds
    bool xOverlap = (ballX + 10 >= brickX) && (ballX <= brickX + brickWidth);
    bool yOverlap = (ballY + 10 >= brickY) && (ballY <= brickY + brickHeight);
    
    return xOverlap && yOverlap;
}

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the given paddle.
 * 
 * @param ball The ball object to check collision for
 * @param paddle The paddle object to check collision with
 * @return bool True if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Get ball and paddle positions and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballDx = ball.getDx();
    float ballDy = ball.getDy();
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's bounds overlap with paddle's bounds
    bool xOverlap = (ballX + 10 >= paddleX) && (ballX <= paddleX + paddleWidth);
    bool yOverlap = (ballY + 10 >= paddleY) && (ballY <= paddleY + paddleHeight);
    
    return xOverlap && yOverlap;
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the game boundaries (walls).
 * 
 * @param ball The ball object to check collision for
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return bool True if collision with wall occurred, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) {
    float ballX = ball.getX();
    float ballY = ball.getY();
    
    // Check for collision with left or right walls
    if (ballX <= 0 || ballX >= screenWidth - 10) {
        return true;
    }
    
    // Check for collision with top wall
    if (ballY <= 0) {
        return true;
    }
    
    // No collision with walls
    return false;
}

/**
 * @brief Handle collision response
 * 
 * Updates the ball's velocity based on the type of collision that occurred.
 * 
 * @param ball The ball object to update velocity for
 * @param brick The brick that was hit (optional)
 * @param paddle The paddle that was hit (optional)
 * @return std::string Status message indicating the result of the collision response
 */
std::string Collision::handleCollision(Ball& ball, const Brick* brick, const Paddle* paddle) {
    // Get current velocity
    float dx = ball.getDx();
    float dy = ball.getDy();
    
    // Handle collision with brick
    if (brick != nullptr) {
        // Reverse ball's vertical velocity when hitting brick
        dy = -dy;
        ball.setVelocity(dx, dy);
        return "Collision with brick handled successfully";
    }
    
    // Handle collision with paddle
    if (paddle != nullptr) {
        // Reverse ball's vertical velocity when hitting paddle
        dy = -dy;
        ball.setVelocity(dx, dy);
        return "Collision with paddle handled successfully";
    }
    
    // Handle wall collision (reverse appropriate velocity)
    // This case should be handled separately by detectWallCollision method
    return "No specific collision to handle";
}