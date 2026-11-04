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
 * @brief Constructs a new Paddle object with default position
 * 
 * Initializes the paddle at position (0, 0) with default width and height.
 */
Paddle::Paddle() 
    : x_(0.0f), 
      y_(0.0f), 
      velocity_x_(0.0f), 
      velocity_y_(0.0f),
      width_(100.0f),
      height_(20.0f) {}

/**
 * @brief Moves the paddle according to its current velocity
 * 
 * Updates the paddle's position based on its current velocity. This method
 * should be called each frame to animate the paddle's movement.
 * 
 * @return std::string Status message indicating result of move operation
 */
std::string Paddle::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
    return "Paddle moved successfully";
}

/**
 * @brief Gets the current x-coordinate of the paddle's position
 * 
 * @return float The x-coordinate of the paddle's position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the paddle's position
 * 
 * @return float The y-coordinate of the paddle's position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Sets the paddle's position to the specified coordinates
 * 
 * @param x The new x-coordinate for the paddle
 * @param y The new y-coordinate for the paddle
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Gets the current x-component of the paddle's velocity
 * 
 * @return float The x-component of the paddle's velocity
 */
float Paddle::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Gets the current y-component of the paddle's velocity
 * 
 * @return float The y-component of the paddle's velocity
 */
float Paddle::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Sets the paddle's velocity to the specified components
 * 
 * @param vx The new x-component of the paddle's velocity
 * @param vy The new y-component of the paddle's velocity
 */
void Paddle::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

/**
 * @brief Gets the width of the paddle
 * 
 * @return float The width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the paddle
 * 
 * @return float The height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}