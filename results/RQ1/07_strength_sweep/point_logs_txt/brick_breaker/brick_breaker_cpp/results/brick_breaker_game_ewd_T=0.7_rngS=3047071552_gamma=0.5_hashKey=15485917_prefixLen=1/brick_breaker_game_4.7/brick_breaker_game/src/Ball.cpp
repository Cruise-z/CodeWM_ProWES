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
 * @brief Construct a new Ball object with default parameters
 * 
 * Creates a ball with default position at center (0, 0), zero velocity,
 * and a radius of 10 units.
 */
Ball::Ball() 
    : x_(0.0),
      y_(0.0),
      velocity_x_(0.0),
      velocity_y_(0.0),
      radius_(10.0) {}

/**
 * @brief Construct a new Ball object with custom parameters
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 * @param radius Ball radius
 * @param velocity_x Initial horizontal velocity
 * @param velocity_y Initial vertical velocity
 */
Ball::Ball(double x, double y, double radius, double velocity_x, double velocity_y)
    : x_(x),
      y_(y),
      velocity_x_(velocity_x),
      velocity_y_(velocity_y),
      radius_(radius) {}

/**
 * @brief Move the ball according to its current velocity
 * 
 * Updates the ball's position based on its velocity. This method should
 * be called each frame to animate the ball's movement.
 * 
 * @return std::string Status message
 */
std::string Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
    return "Ball moved successfully";
}

/**
 * @brief Get the current X position of the ball
 * 
 * @return double X coordinate
 */
double Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return double Y coordinate
 */
double Ball::getY() const {
    return y_;
}

/**
 * @brief Get the ball's radius
 * 
 * @return double Radius value
 */
double Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Get the current horizontal velocity
 * 
 * @return double Horizontal velocity
 */
double Ball::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Get the current vertical velocity
 * 
 * @return double Vertical velocity
 */
double Ball::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Set the ball's position
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the ball's velocity
 * 
 * @param velocity_x New horizontal velocity
 * @param velocity_y New vertical velocity
 */
void Ball::setVelocity(double velocity_x, double velocity_y) {
    velocity_x_ = velocity_x;
    velocity_y_ = velocity_y;
}

/**
 * @brief Reverse the horizontal velocity (bounce off walls/paddle)
 * 
 */
void Ball::reverseVelocityX() {
    velocity_x_ = -velocity_x_;
}

/**
 * @brief Reverse the vertical velocity (bounce off walls/bricks)
 * 
 */
void Ball::reverseVelocityY() {
    velocity_y_ = -velocity_y_;
}