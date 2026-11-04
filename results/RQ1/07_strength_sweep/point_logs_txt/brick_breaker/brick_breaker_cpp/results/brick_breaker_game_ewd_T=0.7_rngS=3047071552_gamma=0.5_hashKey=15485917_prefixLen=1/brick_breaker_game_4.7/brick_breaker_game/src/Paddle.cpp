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
#include <iostream>

/**
 * @brief Construct a new Paddle object with default parameters
 * 
 * Creates a paddle with default position at (0, 0), width of 100 units,
 * height of 20 units, and velocity of 5 units per move.
 */
Paddle::Paddle() 
    : x_(0.0),
      y_(0.0),
      width_(100.0),
      height_(20.0),
      velocity_(5.0) {}

/**
 * @brief Construct a new Paddle object with custom parameters
 * 
 * @param x Initial X coordinate of the top-left corner
 * @param y Initial Y coordinate of the top-left corner
 * @param width Paddle width
 * @param height Paddle height
 * @param velocity Paddle movement speed
 */
Paddle::Paddle(double x, double y, double width, double height, double velocity)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      velocity_(velocity) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it leftward by its velocity amount.
 * This method should be called each frame when left key is pressed.
 * 
 * @return std::string Status message
 */
std::string Paddle::moveLeft() {
    x_ -= velocity_;
    return "Paddle moved left successfully";
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it rightward by its velocity amount.
 * This method should be called each frame when right key is pressed.
 * 
 * @return std::string Status message
 */
std::string Paddle::moveRight() {
    x_ += velocity_;
    return "Paddle moved right successfully";
}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return double X coordinate of the top-left corner
 */
double Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return double Y coordinate of the top-left corner
 */
double Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the paddle's width
 * 
 * @return double Width value
 */
double Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the paddle's height
 * 
 * @return double Height value
 */
double Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Get the paddle's movement velocity
 * 
 * @return double Velocity value
 */
double Paddle::getVelocity() const {
    return velocity_;
}

/**
 * @brief Set the paddle's position
 * 
 * @param x New X coordinate of the top-left corner
 * @param y New Y coordinate of the top-left corner
 */
void Paddle::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}