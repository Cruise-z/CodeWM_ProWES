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

Projectile::Projectile() = default;

Projectile::Projectile(int x, int y) : position_{x, y} {}

void Projectile::move() {
  // Move the projectile forward (in this simple implementation, just increase x)
  position_.x += 10;
  position_.y += 10;
}

bool Projectile::check_collision(int target_x, int target_y) const {
  // Simple collision detection: check if projectile is at the target position
  return (position_.x == target_x && position_.y == target_y);
}

Projectile::Position Projectile::get_position() const {
  return position_;
}