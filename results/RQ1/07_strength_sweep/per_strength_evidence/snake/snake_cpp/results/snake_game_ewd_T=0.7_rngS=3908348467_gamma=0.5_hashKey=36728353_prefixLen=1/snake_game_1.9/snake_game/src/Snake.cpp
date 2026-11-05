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

#include "Snake.h"

Snake::Snake()
    : x_(0),
      y_(0),
      length_(1) {
  // Initialize snake at default position (0, 0) with length 1
}

void Snake::move(int dx, int dy) {
  // Update the snake's head position based on direction
  x_ += dx;
  y_ += dy;
}

void Snake::grow() {
  // Increase the snake's length by one segment
  length_++;
}

int Snake::getX() const {
  // Return the current x-coordinate of the snake's head
  return x_;
}

int Snake::getY() const {
  // Return the current y-coordinate of the snake's head
  return y_;
}

void Snake::setPosition(int x, int y) {
  // Set the position of the snake's head
  x_ = x;
  y_ = y;
}