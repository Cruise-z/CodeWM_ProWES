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

// Default constructor
Ball::Ball() 
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), speed_(1.0f) {}

// Constructor with specified parameters
Ball::Ball(float x, float y, float dx, float dy, float speed)
    : x_(x), y_(y), dx_(dx), dy_(dy), speed_(speed) {}

// Getters
float Ball::getX() const {
    return x_;
}

float Ball::getY() const {
    return y_;
}

float Ball::getSpeed() const {
    return speed_;
}

// Setters
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Ball::setSpeed(float speed) {
    speed_ = speed;
}

// Move the ball according to its velocity
void Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

// Reverse the ball's horizontal direction
void Ball::reverseXDirection() {
    dx_ = -dx_;
}

// Reverse the ball's vertical direction
void Ball::reverseYDirection() {
    dy_ = -dy_;
}