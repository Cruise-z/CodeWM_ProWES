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

#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(0),
      y_(0) {}

// Destructor implementation
Paddle::~Paddle() {}

// Get the current x-coordinate of the paddle
int Paddle::getX() const {
  return x_;
}

// Get the current y-coordinate of the paddle
int Paddle::getY() const {
  return y_;
}

// Set the position of the paddle
void Paddle::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

// Move the paddle to the right
void Paddle::moveRight() {
  x_ += kMoveStep;
}

// Move the paddle to the left
void Paddle::moveLeft() {
  x_ -= kMoveStep;
}