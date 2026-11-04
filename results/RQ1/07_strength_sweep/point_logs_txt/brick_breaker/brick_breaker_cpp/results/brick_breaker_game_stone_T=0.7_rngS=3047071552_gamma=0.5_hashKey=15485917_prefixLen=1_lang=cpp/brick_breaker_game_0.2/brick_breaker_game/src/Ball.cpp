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
 * @brief Construct a new Ball object with default properties
 * 
 * Creates a ball with default position at (0, 0), zero velocity,
 * and a radius of 10.0f.
 */
Ball::Ball() 
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), radius_(10.0f) {}

/**
 * @brief Construct a new Ball object with custom properties
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param dx Initial X velocity
 * @param dy Initial Y velocity
 * @param radius Ball radius
 */
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

/**
 * @brief Get the current X position of the ball
 * 
 * @return float X coordinate
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return float Y coordinate
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the X velocity of the ball
 * 
 * @return float X velocity component
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the Y velocity of the ball
 * 
 * @return float Y velocity component
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * @brief Get the radius of the ball
 * 
 * @return float Ball radius
 */
float Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New X position
 * @param y New Y position
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param dx New X velocity
 * @param dy New Y velocity
 */
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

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