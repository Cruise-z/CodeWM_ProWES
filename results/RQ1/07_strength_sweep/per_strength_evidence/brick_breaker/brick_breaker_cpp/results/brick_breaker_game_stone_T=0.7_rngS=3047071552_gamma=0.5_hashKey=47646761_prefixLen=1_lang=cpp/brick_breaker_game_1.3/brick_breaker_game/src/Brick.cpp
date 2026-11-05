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
    : x_(0),
      y_(0),
      destroyed_(false) {
  // Initialize brick at position (0, 0) and set as not destroyed
}

void Brick::destroy() {
  // Mark the brick as destroyed
  destroyed_ = true;
}

bool Brick::isDestroyed() const {
  // Return the destroyed state of the brick
  return destroyed_;
}

int Brick::getPositionX() const {
  // Return the x-coordinate of the brick's position
  return x_;
}

int Brick::getPositionY() const {
  // Return the y-coordinate of the brick's position
  return y_;
}

void Brick::setPosition(int x, int y) {
  // Set the brick's position
  x_ = x;
  y_ = y;
}