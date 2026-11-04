/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Ball.h"

/*
 * @brief Construct a new Ball object with default position and velocity.
 */
Ball::Ball()
    : x_(400.0f),
      y_(300.0f),
      vx_(2.0f),
      vy_(-2.0f) {}

/*
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/*
 * @brief Move the ball according to its current velocity.
 *
 * This method updates the ball's position based on its velocity.
 */
void Ball::move() {
    x_ += vx_;
    y_ += vy_;
}

/*
 * @brief Get the current x position of the ball.
 *
 * @return float The x coordinate of the ball.
 */
float Ball::getX() const {
    return x_;
}

/*
 * @brief Get the current y position of the ball.
 *
 * @return float The y coordinate of the ball.
 */
float Ball::getY() const {
    return y_;
}

/*
 * @brief Set the position of the ball.
 *
 * @param x The new x coordinate.
 * @param y The new y coordinate.
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/*
 * @brief Get the current velocity in x direction.
 *
 * @return float The x velocity.
 */
float Ball::getVelocityX() const {
    return vx_;
}

/*
 * @brief Get the current velocity in y direction.
 *
 * @return float The y velocity.
 */
float Ball::getVelocityY() const {
    return vy_;
}

/*
 * @brief Set the velocity of the ball.
 *
 * @param vx The new x velocity.
 * @param vy The new y velocity.
 */
void Ball::setVelocity(float vx, float vy) {
    vx_ = vx;
    vy_ = vy;
}

/*
 * @brief Reverse the x velocity of the ball (bounce off walls or paddle).
 */
void Ball::reverseXVelocity() {
    vx_ = -vx_;
}

/*
 * @brief Reverse the y velocity of the ball (bounce off ceiling or bricks).
 */
void Ball::reverseYVelocity() {
    vy_ = -vy_;
}