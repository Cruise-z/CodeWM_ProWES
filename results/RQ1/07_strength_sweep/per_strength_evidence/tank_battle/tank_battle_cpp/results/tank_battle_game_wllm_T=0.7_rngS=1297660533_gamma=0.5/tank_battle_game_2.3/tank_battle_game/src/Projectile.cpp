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

// Constructor implementation
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move method implementation
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

// Check collision method implementation
bool Projectile::check_collision(int x, int y) const {
    return (x_ == x && y_ == y);
}

// Get x coordinate
int Projectile::get_x() const {
    return x_;
}

// Get y coordinate
int Projectile::get_y() const {
    return y_;
}