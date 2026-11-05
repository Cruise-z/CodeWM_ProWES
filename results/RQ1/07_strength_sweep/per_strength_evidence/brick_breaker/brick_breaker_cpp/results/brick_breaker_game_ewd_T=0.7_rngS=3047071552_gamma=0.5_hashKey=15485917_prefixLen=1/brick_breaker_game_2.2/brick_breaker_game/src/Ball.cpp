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
 * Initializes the ball at position (0, 0) with zero velocity.
 */
Ball::Ball() : x_(0), y_(0), vel_x_(0), vel_y_(0) {}

/**
 * @brief Sets the position of the ball
 * 
 * @param x X coordinate of the ball's position
 * @param y Y coordinate of the ball's position
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Gets the current X position of the ball
 * 
 * @return int X coordinate of the ball's position
 */
int Ball::getX() const {
    return x_;
}

/**
 * @brief Gets the current Y position of the ball
 * 
 * @return int Y coordinate of the ball's position
 */
int Ball::getY() const {
    return y_;
}

/**
 * @brief Moves the ball according to its current velocity
 * 
 * Updates the ball's position based on its velocity vector.
 * 
 * @return std::string Status message indicating successful movement
 */
std::string Ball::move() {
    x_ += vel_x_;
    y_ += vel_y_;
    return "Ball moved successfully";
}