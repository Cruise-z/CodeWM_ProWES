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
#include "Tank.h"

Projectile::Projectile() : x_(0), y_(0) {}

Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

void Projectile::move(int x, int y) {
  x_ = x;
  y_ = y;
}

bool Projectile::check_collision(const Tank& target) const {
  // Simple collision detection: check if projectile is at the same position as target
  return (x_ == target.get_x() && y_ == target.get_y());
}

int Projectile::get_x() const {
  return x_;
}

int Projectile::get_y() const {
  return y_;
}