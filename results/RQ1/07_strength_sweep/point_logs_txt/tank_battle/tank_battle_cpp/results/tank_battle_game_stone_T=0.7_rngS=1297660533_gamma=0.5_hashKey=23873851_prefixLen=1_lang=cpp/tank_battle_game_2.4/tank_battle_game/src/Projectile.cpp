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

#include "Projectile.h"

Projectile::Projectile()
    : x_position_(0),
      y_position_(0),
      x_velocity_(10),
      y_velocity_(0),
      active_(true) {}

void Projectile::move() {
  // Update position based on velocity
  x_position_ += x_velocity_;
  y_position_ += y_velocity_;
}

bool Projectile::check_collision() {
  // In a more complex implementation, this would check for collisions
  // For now, we'll simulate a collision after moving a certain distance
  if (x_position_ > 100) {
    active_ = false;
    return true;
  }
  return false;
}