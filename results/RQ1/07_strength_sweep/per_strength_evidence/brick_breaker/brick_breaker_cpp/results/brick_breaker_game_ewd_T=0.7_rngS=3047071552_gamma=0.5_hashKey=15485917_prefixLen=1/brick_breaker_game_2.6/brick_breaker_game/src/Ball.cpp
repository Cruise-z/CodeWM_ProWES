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
#include <cmath>

/**
 * @brief Constructs a new Ball object with default properties
 * 
 * Initializes the ball at position (0, 0) with zero velocity and default speed.
 */
Ball::Ball()
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), speed_(2.0f) {}

/**
 * @brief Gets the current X position of the ball
 * 
 * @return float The X coordinate of the ball's position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Gets the current Y position of the ball
 * 
 * @return float The Y coordinate of the ball's position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Sets the position of the ball
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Gets the X component of the ball's velocity
 * 
 * @return float The X velocity component
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Gets the Y component of the ball's velocity
 * 
 * @return float The Y velocity component
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * @brief Sets the velocity of the ball
 * 
 * @param dx New X velocity component
 * @param dy New Y velocity component
 */
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

/**
 * @brief Moves the ball according to its current velocity
 * 
 * Updates the ball's position based on its current velocity and speed.
 * 
 * @return std::string Status message indicating successful movement
 */
std::string Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
    return "Ball moved successfully";
}