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
 * @brief Construct a new Ball object with default position and velocity.
 */
Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      velocity_x_(2.0f),
      velocity_y_(2.0f) {}

/**
 * @brief Destroy the Ball object.
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball based on its current velocity.
 * 
 * @return std::string Status message of the ball movement
 */
std::string Ball::move() {
  x_ += velocity_x_;
  y_ += velocity_y_;
  return "Ball moved";
}

/**
 * @brief Get the current x position of the ball.
 * 
 * @return float The x coordinate of the ball
 */
float Ball::get_x() const {
  return x_;
}

/**
 * @brief Get the current y position of the ball.
 * 
 * @return float The y coordinate of the ball
 */
float Ball::get_y() const {
  return y_;
}

/**
 * @brief Set the x position of the ball.
 * 
 * @param x The new x coordinate
 */
void Ball::set_x(float x) {
  x_ = x;
}

/**
 * @brief Set the y position of the ball.
 * 
 * @param y The new y coordinate
 */
void Ball::set_y(float y) {
  y_ = y;
}

/**
 * @brief Get the current x velocity of the ball.
 * 
 * @return float The x velocity of the ball
 */
float Ball::get_velocity_x() const {
  return velocity_x_;
}

/**
 * @brief Get the current y velocity of the ball.
 * 
 * @return float The y velocity of the ball
 */
float Ball::get_velocity_y() const {
  return velocity_y_;
}

/**
 * @brief Set the x velocity of the ball.
 * 
 * @param vx The new x velocity
 */
void Ball::set_velocity_x(float vx) {
  velocity_x_ = vx;
}

/**
 * @brief Set the y velocity of the ball.
 * 
 * @param vy The new y velocity
 */
void Ball::set_velocity_y(float vy) {
  velocity_y_ = vy;
}