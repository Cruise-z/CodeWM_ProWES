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

#include "Ball.h"

/**
 * @brief Constructs a new Ball object with default position and velocity
 * 
 * Initializes the ball at position (0, 0) with velocity (0, 0).
 */
Ball::Ball() : x_(0.0f), y_(0.0f), velocity_x_(0.0f), velocity_y_(0.0f) {}

/**
 * @brief Moves the ball according to its current velocity
 * 
 * Updates the ball's position based on its current velocity. This method
 * should be called each frame to animate the ball's movement.
 * 
 * @return std::string Status message indicating result of move operation
 */
std::string Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
    return "Ball moved successfully";
}

/**
 * @brief Gets the current x-coordinate of the ball's position
 * 
 * @return float The x-coordinate of the ball's position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the ball's position
 * 
 * @return float The y-coordinate of the ball's position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Sets the ball's position to the specified coordinates
 * 
 * @param x The new x-coordinate for the ball
 * @param y The new y-coordinate for the ball
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Gets the current x-component of the ball's velocity
 * 
 * @return float The x-component of the ball's velocity
 */
float Ball::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Gets the current y-component of the ball's velocity
 * 
 * @return float The y-component of the ball's velocity
 */
float Ball::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Sets the ball's velocity to the specified components
 * 
 * @param vx The new x-component of the ball's velocity
 * @param vy The new y-component of the ball's velocity
 */
void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}