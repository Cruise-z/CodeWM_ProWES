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
 * @brief Construct a new Ball object with default position and velocity
 */
Ball::Ball() : x_(400.0f), y_(300.0f), velocity_x_(2.0f), velocity_y_(-2.0f) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() {}

/**
 * @brief Move the ball according to its current velocity
 * 
 * This method updates the ball's position based on its velocity.
 * It should be called each frame to animate the ball's movement.
 * 
 * @return std::string Status message of the move operation
 */
std::string Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
    return "Ball moved successfully";
}

/**
 * @brief Get the current X position of the ball
 * 
 * @return float The X coordinate of the ball's position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return float The Y coordinate of the ball's position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the X velocity of the ball
 * 
 * @return float The velocity in the X direction
 */
float Ball::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Get the Y velocity of the ball
 * 
 * @return float The velocity in the Y direction
 */
float Ball::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param vx The new X velocity
 * @param vy The new Y velocity
 */
void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}