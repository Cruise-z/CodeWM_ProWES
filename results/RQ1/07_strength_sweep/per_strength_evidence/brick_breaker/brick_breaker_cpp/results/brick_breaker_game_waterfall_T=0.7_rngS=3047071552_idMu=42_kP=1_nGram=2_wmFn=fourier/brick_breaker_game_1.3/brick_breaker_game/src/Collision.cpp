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
 * Checks if the ball has collided with the paddle based on their positions
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return isColliding(ball, paddle);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return isColliding(ball, brick);
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has hit any of the game boundaries (top, bottom, left, right)
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return true if collision with wall detected
 * @return false if no collision with walls
 */
bool Collision::detectWallCollision(const Ball& ball, int screenWidth, int screenHeight) const {
    return (ball.getX() <= 0) || 
           (ball.getX() >= screenWidth - 10) ||
           (ball.getY() <= 0) || 
           (ball.getY() >= screenHeight - 10);
}

/**
 * @brief Check if ball and paddle are colliding
 * 
 * Helper method to check if the ball and paddle overlap
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if colliding
 * @return false if not colliding
 */
bool Collision::isColliding(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    return (ball.getX() + 10 > paddle.getX() && 
            ball.getX() < paddle.getX() + paddle.getWidth() &&
            ball.getY() + 10 > paddle.getY() && 
            ball.getY() < paddle.getY() + paddle.getHeight());
}

/**
 * @brief Check if ball and brick are colliding
 * 
 * Helper method to check if the ball and brick overlap
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if colliding
 * @return false if not colliding
 */
bool Collision::isColliding(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    return (ball.getX() + 10 > brick.getX() && 
            ball.getX() < brick.getX() + brick.getWidth() &&
            ball.getY() + 10 > brick.getY() && 
            ball.getY() < brick.getY() + brick.getHeight());
}