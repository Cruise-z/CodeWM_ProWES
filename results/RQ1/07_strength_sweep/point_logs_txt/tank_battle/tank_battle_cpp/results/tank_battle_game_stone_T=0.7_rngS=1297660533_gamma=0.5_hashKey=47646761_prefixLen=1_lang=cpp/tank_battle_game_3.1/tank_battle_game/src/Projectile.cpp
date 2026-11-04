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
      velocity_x_(5),
      velocity_y_(0),
      active_(true) {}

void Projectile::move() {
  // Move the projectile based on its velocity
  x_position_ += velocity_x_;
  y_position_ += velocity_y_;
}

bool Projectile::check_collision() {
  // Simple collision detection - in a real game this would be more complex
  // For now, we'll consider a collision if the projectile moves beyond a certain distance
  // This is a placeholder implementation for demonstration purposes
  return (x_position_ > 100 || y_position_ > 100 || x_position_ < 0 || y_position_ < 0);
}