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

Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Projectile::move() {
  x_ += dx_;
  y_ += dy_;
}

bool Projectile::check_collision(int target_x, int target_y) const {
  return (x_ == target_x && y_ == target_y);
}

int Projectile::get_x() const {
  return x_;
}

int Projectile::get_y() const {
  return y_;
}

int Projectile::get_dx() const {
  return dx_;
}

int Projectile::get_dy() const {
  return dy_;
}