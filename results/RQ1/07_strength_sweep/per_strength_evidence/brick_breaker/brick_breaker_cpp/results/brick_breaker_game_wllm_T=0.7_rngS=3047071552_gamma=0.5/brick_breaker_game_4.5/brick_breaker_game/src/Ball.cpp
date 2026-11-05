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

Ball::Ball()
    : x_pos_(0.0f),
      y_pos_(0.0f),
      x_vel_(1.0f),
      y_vel_(1.0f) {}

void Ball::move() {
  x_pos_ += x_vel_;
  y_pos_ += y_vel_;
}

float Ball::getPositionX() const {
  return x_pos_;
}

float Ball::getPositionY() const {
  return y_pos_;
}

float Ball::getVelocityX() const {
  return x_vel_;
}

float Ball::getVelocityY() const {
  return y_vel_;
}

void Ball::setPositionX(float x) {
  x_pos_ = x;
}

void Ball::setPositionY(float y) {
  y_pos_ = y;
}

void Ball::setVelocityX(float vx) {
  x_vel_ = vx;
}

void Ball::setVelocityY(float vy) {
  y_vel_ = vy;
}