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
 * @brief Constructs a new Ball object with default position and velocity.
 */
Ball::Ball()
    : x_(0),
      y_(0),
      dx_(2),
      dy_(2) {}

/**
 * @brief Moves the ball according to its current velocity.
 * 
 * Updates the ball's position based on its x and y velocity components.
 */
void Ball::move() {
  x_ += dx_;
  y_ += dy_;
}

/**
 * @brief Sets the ball's position.
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/**
 * @brief Gets the ball's current x position.
 * 
 * @return The x coordinate of the ball
 */
int Ball::getPositionX() const {
  return x_;
}

/**
 * @brief Gets the ball's current y position.
 * 
 * @return The y coordinate of the ball
 */
int Ball::getPositionY() const {
  return y_;
}

/**
 * @brief Sets the ball's velocity.
 * 
 * @param dx The change in x position per move
 * @param dy The change in y position per move
 */
void Ball::setVelocity(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

/**
 * @brief Gets the ball's current x velocity.
 * 
 * @return The x velocity of the ball
 */
int Ball::getVelocityX() const {
  return dx_;
}

/**
 * @brief Gets the ball's current y velocity.
 * 
 * @return The y velocity of the ball
 */
int Ball::getVelocityY() const {
  return dy_;
}