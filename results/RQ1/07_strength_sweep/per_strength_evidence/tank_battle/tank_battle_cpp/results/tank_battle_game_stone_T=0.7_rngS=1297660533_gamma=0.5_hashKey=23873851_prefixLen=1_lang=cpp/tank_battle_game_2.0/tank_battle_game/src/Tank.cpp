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
#include "Projectile.h"

/// @brief Construct a new Tank object at position (0, 0)
Tank::Tank() : x_(0), y_(0) {}

/// @brief Move the tank by dx, dy units
/// @param dx horizontal displacement
/// @param dy vertical displacement
void Tank::move(int dx, int dy) {
  x_ += dx;
  y_ += dy;
}

/// @brief Fire a projectile from the tank's current position
/// @return Projectile object fired from the tank
Projectile Tank::fire() {
  return Projectile(x_, y_);
}

/// @brief Get the current x position of the tank
/// @return x coordinate
int Tank::get_x() const {
  return x_;
}

/// @brief Get the current y position of the tank
/// @return y coordinate
int Tank::get_y() const {
  return y_;
}