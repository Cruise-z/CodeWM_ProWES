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
#include <string>

/**
 * @brief Constructs a new Paddle object with default properties
 * 
 * Initializes the paddle with default position (0, 0), size (100, 20),
 * and velocity (5.0).
 */
Paddle::Paddle() 
    : x_(0.0), 
      y_(0.0), 
      width_(100.0), 
      height_(20.0), 
      velocity_(5.0) {}

/**
 * @brief Constructs a new Paddle object with custom properties
 * 
 * @param x Initial x coordinate of the top-left corner
 * @param y Initial y coordinate of the top-left corner
 * @param width Width of the paddle
 * @param height Height of the paddle
 * @param velocity Velocity of the paddle movement
 */
Paddle::Paddle(double x, double y, double width, double height, double velocity)
    : x_(x), 
      y_(y), 
      width_(width), 
      height_(height), 
      velocity_(velocity) {}

/**
 * @brief Gets the current x coordinate of the paddle
 * 
 * @return double The x coordinate
 */
double Paddle::getX() const {
    return x_;
}

/**
 * @brief Gets the current y coordinate of the paddle
 * 
 * @return double The y coordinate
 */
double Paddle::getY() const {
    return y_;
}

/**
 * @brief Gets the width of the paddle
 * 
 * @return double The width
 */
double Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the paddle
 * 
 * @return double The height
 */
double Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Gets the velocity of the paddle
 * 
 * @return double The velocity
 */
double Paddle::getVelocity() const {
    return velocity_;
}

/**
 * @brief Sets the position of the paddle
 * 
 * @param x New x coordinate of the top-left corner
 * @param y New y coordinate of the top-left corner
 */
void Paddle::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Sets the velocity of the paddle
 * 
 * @param velocity New velocity of the paddle movement
 */
void Paddle::setVelocity(double velocity) {
    velocity_ = velocity;
}

/**
 * @brief Moves the paddle left
 * 
 * Updates the paddle's x position to move it left based on its velocity.
 * 
 * @return std::string Status message indicating successful movement
 */
std::string Paddle::moveLeft() {
    x_ -= velocity_;
    return "Paddle moved left successfully";
}

/**
 * @brief Moves the paddle right
 * 
 * Updates the paddle's x position to move it right based on its velocity.
 * 
 * @return std::string Status message indicating successful movement
 */
std::string Paddle::moveRight() {
    x_ += velocity_;
    return "Paddle moved right successfully";
}