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

Projectile::Projectile() : x_position_(0), y_position_(0) {}

Projectile::Projectile(int x, int y) : x_position_(x), y_position_(y) {}

void Projectile::move(int x, int y) {
  x_position_ = x;
  y_position_ = y;
}

bool Projectile::check_collision(int x, int y) const {
  return (x_position_ == x && y_position_ == y);
}

int Projectile::get_x_position() const {
  return x_position_;
}

int Projectile::get_y_position() const {
  return y_position_;
}