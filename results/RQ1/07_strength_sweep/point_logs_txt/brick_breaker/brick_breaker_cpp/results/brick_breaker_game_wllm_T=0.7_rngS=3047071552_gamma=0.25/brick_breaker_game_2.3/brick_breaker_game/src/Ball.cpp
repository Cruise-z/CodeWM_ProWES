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
#include <cstdlib>
#include <ctime>

Ball::Ball() : x_(320.0f), y_(240.0f), dx_(2.0f), dy_(2.0f), radius_(10.0f) {
  // Initialize random seed
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

float Ball::getX() const {
  return x_;
}

float Ball::getY() const {
  return y_;
}

float Ball::getRadius() const {
  return radius_;
}

void Ball::setPosition(float x, float y) {
  x_ = x;
  y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
  dx_ = dx;
  dy_ = dy;
}

void Ball::move() {
  x_ += dx_;
  y_ += dy_;
}

void Ball::bounceY() {
  dy_ = -dy_;
}

void Ball::bounceX() {
  dx_ = -dx_;
}

void Ball::reset() {
  // Reset to center position
  x_ = 320.0f;
  y_ = 240.0f;
  
  // Randomize direction but ensure it moves towards the player
  dx_ = (std::rand() % 2 == 0) ? 2.0f : -2.0f;
  dy_ = 2.0f;
}