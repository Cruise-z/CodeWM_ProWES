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

Projectile::Projectile() : x_(0), y_(0), dx_(1), dy_(0) {}

Projectile::Projectile(int x, int y) : x_(x), y_(y), dx_(1), dy_(0) {}

void Projectile::move() {
  x_ += dx_;
  y_ += dy_;
}

bool Projectile::check_collision(const Tank& tank) const {
  return (x_ == tank.get_x() && y_ == tank.get_y());
}

void Projectile::set_direction(int dx, int dy) {
  dx_ = dx;
  dy_ = dy;
}

void Projectile::set_position(int x, int y) {
  x_ = x;
  y_ = y;
}

int Projectile::get_x() const {
  return x_;
}

int Projectile::get_y() const {
  return y_;
}