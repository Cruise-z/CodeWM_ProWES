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

void Projectile::move() {
    // Simple movement logic - move up by 1 unit
    y_ += 1;
}

bool Projectile::check_collision(const Tank& tank) const {
    // Collision occurs when projectile and tank occupy the same position
    return (x_ == tank.getX() && y_ == tank.getY());
}

void Projectile::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

int Projectile::getX() const {
    return x_;
}

int Projectile::getY() const {
    return y_;
}