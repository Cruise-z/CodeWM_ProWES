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

#include "Brick.h"

Brick::Brick()
    : x_(50),       // Default position
      y_(50),
      width_(80),
      height_(20),
      alive_(true) {
  // Constructor initializes brick at default position with default size and alive state
}

std::string Brick::destroy() {
  // Mark the brick as destroyed
  alive_ = false;
  
  // Return success status
  return "Brick destroyed successfully";
}

bool Brick::isAlive() const {
  return alive_;
}

void Brick::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

int Brick::getX() const {
  return x_;
}

int Brick::getY() const {
  return y_;
}

int Brick::getWidth() const {
  return width_;
}

int Brick::getHeight() const {
  return height_;
}