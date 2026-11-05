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

// Constructor implementation
Ball::Ball()
    : x_(0),
      y_(0),
      vx_(0),
      vy_(0) {}

// Destructor implementation
Ball::~Ball() {}

// Get the current x-coordinate of the ball
int Ball::getX() const {
  return x_;
}

// Get the current y-coordinate of the ball
int Ball::getY() const {
  return y_;
}

// Set the position of the ball
void Ball::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

// Get the current x-velocity of the ball
int Ball::getVelocityX() const {
  return vx_;
}

// Get the current y-velocity of the ball
int Ball::getVelocityY() const {
  return vy_;
}

// Set the velocity of the ball
void Ball::setVelocity(int vx, int vy) {
  vx_ = vx;
  vy_ = vy;
}

// Move the ball according to its current velocity
void Ball::move() {
  x_ += vx_;
  y_ += vy_;
}