/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/*
 * @brief Construct a new Collision object
 */
Collision::Collision() = default;

/*
 * @brief Destroy the Collision object
 */
Collision::~Collision() = default;

/*
 * @brief Detect collision between ball and paddle.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true If collision detected
 * @return false If no collision detected
 */
bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    float ballLeft = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ballRight = ball.getX() + 10.0f;
    float ballTop = ball.getY() - 10.0f;
    float ballBottom = ball.getY() + 10.0f;
    
    float paddleLeft = paddle.getX();
    float paddleRight = paddle.getX() + paddle.getWidth();
    float paddleTop = paddle.getY();
    float paddleBottom = paddle.getY() + paddle.getHeight();
    
    return ballRight > paddleLeft && 
           ballLeft < paddleRight && 
           ballBottom > paddleTop && 
           ballTop < paddleBottom;
}

/*
 * @brief Detect collision between ball and brick.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true If collision detected
 * @return false If no collision detected
 */
bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) const {
    if (brick.isDestroyed()) {
        return false;
    }
    
    float ballLeft = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ballRight = ball.getX() + 10.0f;
    float ballTop = ball.getY() - 10.0f;
    float ballBottom = ball.getY() + 10.0f;
    
    float brickLeft = brick.getX();
    float brickRight = brick.getX() + brick.getWidth();
    float brickTop = brick.getY();
    float brickBottom = brick.getY() + brick.getHeight();
    
    return ballRight > brickLeft && 
           ballLeft < brickRight && 
           ballBottom > brickTop && 
           ballTop < brickBottom;
}

/*
 * @brief Detect collision between ball and wall boundaries.
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the screen
 * @param screenHeight Height of the screen
 * @return true If collision with wall detected
 * @return false If no collision with wall detected
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    float ballLeft = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ballRight = ball.getX() + 10.0f;
    float ballTop = ball.getY() - 10.0f;
    float ballBottom = ball.getY() + 10.0f;
    
    return ballLeft <= 0.0f || 
           ballRight >= screenWidth || 
           ballTop <= 0.0f || 
           ballBottom >= screenHeight;
}

/*
 * @brief Handle collision response between ball and paddle.
 * 
 * @param ball Reference to the ball object to modify
 * @param paddle Reference to the paddle object
 */
void Collision::handleBallPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse Y velocity when hitting paddle
    ball.reverseYVelocity();
    
    // Optional: Add some angle variation based on where ball hits paddle
    float hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
    float bounceAngle = (hitPosition - 0.5f) * 2.0f; // Range from -1 to 1
    
    // Adjust X velocity based on hit position
    ball.setVelocity(bounceAngle * 3.0f, ball.getVelocityY());
}

/*
 * @brief Handle collision response between ball and brick.
 * 
 * @param ball Reference to the ball object to modify
 * @param brick Reference to the brick object to potentially destroy
 */
void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse Y velocity when hitting brick
    ball.reverseYVelocity();
    
    // Destroy the brick
    brick.destroy();
}

/*
 * @brief Handle collision response between ball and wall boundaries.
 * 
 * @param ball Reference to the ball object to modify
 * @param screenWidth Width of the screen
 * @param screenHeight Height of the screen
 */
void Collision::handleWallCollision(Ball& ball, float screenWidth, float screenHeight) const {
    float ballLeft = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ballRight = ball.getX() + 10.0f;
    float ballTop = ball.getY() - 10.0f;
    float ballBottom = ball.getY() + 10.0f;
    
    if (ballLeft <= 0.0f || ballRight >= screenWidth) {
        ball.reverseXVelocity();
    }
    
    if (ballTop <= 0.0f) {
        ball.reverseYVelocity();
    }
    
    // Ball hits bottom - game over condition
    if (ballBottom >= screenHeight) {
        // In a real implementation, this might trigger game over logic
        // For now, just reverse Y velocity
        ball.reverseYVelocity();
    }
}