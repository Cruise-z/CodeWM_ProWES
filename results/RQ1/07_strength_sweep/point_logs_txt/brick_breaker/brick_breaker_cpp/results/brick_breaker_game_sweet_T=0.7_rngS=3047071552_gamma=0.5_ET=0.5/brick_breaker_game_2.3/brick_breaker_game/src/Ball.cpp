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
 * @brief Construct a new Ball object with default parameters
 * 
 * Creates a ball with default position at (0, 0), zero velocity,
 * and a radius of 5 units.
 */
Ball::Ball()
    : x_(0),
      y_(0),
      dx_(0),
      dy_(0),
      radius_(5) {}

/**
 * @brief Construct a new Ball object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param dx Initial X velocity
 * @param dy Initial Y velocity
 * @param radius Ball radius
 */
Ball::Ball(int x, int y, int dx, int dy, int radius)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy),
      radius_(radius) {}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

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
 * @brief Set the ball's position
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the ball's radius
 * 
 * @return int Radius of the ball
 */
int Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Reverse the ball's horizontal direction
 * 
 * Changes the sign of the X velocity to bounce the ball horizontally.
 */
void Ball::reverseHorizontalDirection() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the ball's vertical direction
 * 
 * Changes the sign of the Y velocity to bounce the ball vertically.
 */
void Ball::reverseVerticalDirection() {
    dy_ = -dy_;
}