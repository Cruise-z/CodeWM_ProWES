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

Projectile::Projectile(int x, int y, int vel_x, int vel_y)
    : position_(x, y), velocity_(vel_x, vel_y) {}

void Projectile::move() {
  position_.first += velocity_.first;
  position_.second += velocity_.second;
}

bool Projectile::check_collision(int target_x, int target_y) const {
  return (position_.first == target_x && position_.second == target_y);
}

std::pair<int, int> Projectile::get_position() const {
  return position_;
}

std::pair<int, int> Projectile::get_velocity() const {
  return velocity_;
}