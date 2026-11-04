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

// Default constructor
Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      dx_(0.0f),
      dy_(0.0f),
      radius_(10.0f) {}

// Constructor with specified parameters
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x),
      y_(y),
      dx_(dx),
      dy_(dy),
      radius_(radius) {}

// Getters
float Ball::getX() const { return x_; }

float Ball::getY() const { return y_; }

float Ball::getDx() const { return dx_; }

float Ball::getDy() const { return dy_; }

float Ball::getRadius() const { return radius_; }

// Setters
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}