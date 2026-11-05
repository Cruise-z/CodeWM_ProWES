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
Ball::Ball()
    : x_(0),
      y_(0),
      dx_(1),
      dy_(1) {}

/**
 * @brief Get the current X position of the ball
 * 
 * @return int X coordinate
 */
int Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return int Y coordinate
 */
int Ball::getY() const {
    return y_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the ball according to its velocity
 * 
 * This function updates the ball's position based on its current velocity
 * and should be called each frame to animate the ball's movement.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}