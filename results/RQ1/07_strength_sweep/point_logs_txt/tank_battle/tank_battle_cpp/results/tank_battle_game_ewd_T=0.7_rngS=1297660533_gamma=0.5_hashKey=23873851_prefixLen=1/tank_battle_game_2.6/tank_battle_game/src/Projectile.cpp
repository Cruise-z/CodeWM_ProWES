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

Projectile::Projectile() : x_(0), y_(0), vel_x_(0), vel_y_(0) {}

Projectile::Projectile(int x, int y, int vel_x, int vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

void Projectile::move() {
  x_ += vel_x_;
  y_ += vel_y_;
}

int Projectile::get_x() const {
  return x_;
}

int Projectile::get_y() const {
  return y_;
}

bool Projectile::check_collision(int other_x, int other_y) const {
  return (x_ == other_x && y_ == other_y);
}