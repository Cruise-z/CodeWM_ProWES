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
#include <string>

/**
 * @brief Constructs a new Ball object with default properties
 * 
 * Initializes the ball with default position (0, 0), zero velocity,
 * and a radius of 10.0.
 */
Ball::Ball() 
    : x_(0.0), 
      y_(0.0), 
      velocity_x_(0.0), 
      velocity_y_(0.0), 
      radius_(10.0) {}

/**
 * @brief Constructs a new Ball object with custom properties
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param velocity_x Initial velocity in x direction
 * @param velocity_y Initial velocity in y direction
 * @param radius Radius of the ball
 */
Ball::Ball(double x, double y, double velocity_x, double velocity_y, double radius)
    : x_(x), 
      y_(y), 
      velocity_x_(velocity_x), 
      velocity_y_(velocity_y), 
      radius_(radius) {}

/**
 * @brief Gets the current x coordinate of the ball
 * 
 * @return double The x coordinate
 */
double Ball::getX() const {
    return x_;
}

/**
 * @brief Gets the current y coordinate of the ball
 * 
 * @return double The y coordinate
 */
double Ball::getY() const {
    return y_;
}

/**
 * @brief Gets the current velocity in x direction
 * 
 * @return double The velocity in x direction
 */
double Ball::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Gets the current velocity in y direction
 * 
 * @return double The velocity in y direction
 */
double Ball::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Gets the radius of the ball
 * 
 * @return double The radius
 */
double Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Sets the position of the ball
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Ball::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Sets the velocity of the ball
 * 
 * @param velocity_x New velocity in x direction
 * @param velocity_y New velocity in y direction
 */
void Ball::setVelocity(double velocity_x, double velocity_y) {
    velocity_x_ = velocity_x;
    velocity_y_ = velocity_y;
}

/**
 * @brief Moves the ball according to its current velocity
 * 
 * Updates the ball's position based on its current velocity.
 * 
 * @return std::string Status message indicating successful movement
 */
std::string Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
    return "Ball moved successfully";
}