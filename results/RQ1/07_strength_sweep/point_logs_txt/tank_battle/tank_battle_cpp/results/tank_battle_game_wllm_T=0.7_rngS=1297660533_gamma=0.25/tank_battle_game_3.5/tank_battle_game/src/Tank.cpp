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

#include "Tank.h"

Tank::Tank(int x, int y) : x_(x), y_(y) {}

void Tank::move(int dx, int dy) {
  x_ += dx;
  y_ += dy;
}

Projectile Tank::fire() const {
  // Create a projectile at the tank's current position
  // Moving in the positive x direction (simple example)
  return Projectile(x_, y_, 1, 0);
}

int Tank::get_x() const {
  return x_;
}

int Tank::get_y() const {
  return y_;
}