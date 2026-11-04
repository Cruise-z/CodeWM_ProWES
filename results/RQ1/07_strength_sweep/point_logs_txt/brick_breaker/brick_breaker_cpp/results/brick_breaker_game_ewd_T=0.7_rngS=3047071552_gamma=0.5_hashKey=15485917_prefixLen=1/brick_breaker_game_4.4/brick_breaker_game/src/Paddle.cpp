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
 * Initializes the paddle with default position (0, 0), size (100, 20), and velocity 5
 */
Paddle::Paddle() 
    : x_(0.0), y_(0.0), width_(100.0), height_(20.0), velocity_(5.0) {}

/**
 * @brief Constructs a new Paddle object with specified properties
 * 
 * @param x Initial x position
 * @param y Initial y position
 * @param width Paddle width
 * @param height Paddle height
 * @param velocity Paddle movement velocity
 */
Paddle::Paddle(double x, double y, double width, double height, double velocity)
    : x_(x), y_(y), width_(width), height_(height), velocity_(velocity) {}

/**
 * @brief Gets the current x position of the paddle
 * 
 * @return double The x coordinate
 */
double Paddle::getX() const {
    return x_;
}

/**
 * @brief Gets the current y position of the paddle
 * 
 * @return double The y coordinate
 */
double Paddle::getY() const {
    return y_;
}

/**
 * @brief Gets the width of the paddle
 * 
 * @return double The paddle width
 */
double Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the paddle
 * 
 * @return double The paddle height
 */
double Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Gets the movement velocity of the paddle
 * 
 * @return double The paddle velocity
 */
double Paddle::getVelocity() const {
    return velocity_;
}

/**
 * @brief Sets the position of the paddle
 * 
 * @param x New x position
 * @param y New y position
 */
void Paddle::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Sets the velocity of the paddle
 * 
 * @param velocity New velocity
 */
void Paddle::setVelocity(double velocity) {
    velocity_ = velocity;
}

/**
 * @brief Moves the paddle left
 * 
 * Updates the paddle's x position to move it left based on its velocity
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
 * Updates the paddle's x position to move it right based on its velocity
 * 
 * @return std::string Status message indicating successful movement
 */
std::string Paddle::moveRight() {
    x_ += velocity_;
    return "Paddle moved right successfully";
}