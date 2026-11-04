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

#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default position and velocity
 * 
 * Initializes the paddle at position (0, 0) with zero velocity.
 */
Paddle::Paddle() : x_(0.0f), y_(0.0f), velocity_x_(0.0f), velocity_y_(0.0f) {}

/**
 * @brief Move the paddle according to its current velocity
 * 
 * Updates the paddle's position based on its current velocity.
 * This method should be called each frame to animate the paddle's movement.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Paddle::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
    return "Paddle moved successfully";
}

/**
 * @brief Get the current x-coordinate of the paddle
 * 
 * @return float The x-coordinate of the paddle's position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the paddle
 * 
 * @return float The y-coordinate of the paddle's position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x The new x-coordinate for the paddle
 * @param y The new y-coordinate for the paddle
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current velocity in the x-direction
 * 
 * @return float The velocity in the x-direction
 */
float Paddle::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Get the current velocity in the y-direction
 * 
 * @return float The velocity in the y-direction
 */
float Paddle::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Set the velocity of the paddle
 * 
 * @param vx The new velocity in the x-direction
 * @param vy The new velocity in the y-direction
 */
void Paddle::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}