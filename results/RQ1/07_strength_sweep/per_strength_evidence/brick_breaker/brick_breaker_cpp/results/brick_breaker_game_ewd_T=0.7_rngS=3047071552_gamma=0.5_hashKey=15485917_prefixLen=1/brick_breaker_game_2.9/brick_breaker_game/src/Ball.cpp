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
 * 
 * Default position is (0, 0) and default velocity is (5, 5).
 */
Ball::Ball() : x_(0.0f), y_(0.0f), dx_(5.0f), dy_(5.0f) {}

/**
 * @brief Construct a new Ball object with specified position and velocity
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Velocity in x direction
 * @param dy Velocity in y direction
 */
Ball::Ball(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Move the ball according to its current velocity
 * 
 * Updates the ball's position based on its velocity.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Ball::move() {
    x_ += dx_;
    y_ += dy_;
    return "Ball moved successfully";
}

/**
 * @brief Get the current x position of the ball
 * 
 * @return float Current x coordinate
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the ball
 * 
 * @return float Current y coordinate
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the current x velocity of the ball
 * 
 * @return float Current velocity in x direction
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the current y velocity of the ball
 * 
 * @return float Current velocity in y direction
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param dx New velocity in x direction
 * @param dy New velocity in y direction
 */
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}