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

#include "Tank.h"
#include "Projectile.h"

Tank::Tank() : position_{0, 0} {}

Tank::Tank(int x, int y) : position_{x, y} {}

void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    return new Projectile(position_.x, position_.y);
}

Tank::Position Tank::get_position() const {
    return position_;
}