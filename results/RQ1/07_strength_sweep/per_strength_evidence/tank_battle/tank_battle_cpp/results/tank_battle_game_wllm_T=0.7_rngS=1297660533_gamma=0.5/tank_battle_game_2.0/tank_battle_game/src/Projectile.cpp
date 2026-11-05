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

Projectile::Projectile() : x_(0.0f), y_(0.0f) {}

Projectile::Projectile(float x, float y) : x_(x), y_(y) {}

std::pair<float, float> Projectile::get_position() const {
    return std::make_pair(x_, y_);
}

void Projectile::move() {
    y_ += kSpeed_;
}

bool Projectile::check_collision(float x, float y) const {
    return (x_ == x) && (y_ == y);
}