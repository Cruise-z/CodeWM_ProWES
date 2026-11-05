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
Ball::Ball() : x_(400), y_(300), dx_(2), dy_(2) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball according to its current velocity
 * 
 * Updates the ball's position based on its velocity vector
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Set the ball's position
 * 
 * @param x X coordinate of the ball's position
 * @param y Y coordinate of the ball's position
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the ball's current X position
 * 
 * @return int Current X position
 */
int Ball::getX() const {
    return x_;
}

/**
 * @brief Get the ball's current Y position
 * 
 * @return int Current Y position
 */
int Ball::getY() const {
    return y_;
}

/**
 * @brief Set the ball's velocity
 * 
 * @param dx Change in X position per frame
 * @param dy Change in Y position per frame
 */
void Ball::setVelocity(int dx, int dy) {
    dx_ = dx;
    dy_ = dy;
}

/**
 * @brief Get the ball's current X velocity
 * 
 * @return int Current X velocity
 */
int Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the ball's current Y velocity
 * 
 * @return int Current Y velocity
 */
int Ball::getDy() const {
    return dy_;
}

/**
 * @brief Reverse the ball's horizontal velocity
 * 
 * Used when the ball hits a wall or paddle
 */
void Ball::reverseX() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the ball's vertical velocity
 * 
 * Used when the ball hits a wall or ceiling/floor
 */
void Ball::reverseY() {
    dy_ = -dy_;
}