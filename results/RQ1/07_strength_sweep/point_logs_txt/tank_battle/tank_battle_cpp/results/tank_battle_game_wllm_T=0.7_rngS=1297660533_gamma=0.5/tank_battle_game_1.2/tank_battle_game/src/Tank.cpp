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

Tank::Tank() : x_(0.0f), y_(0.0f) {}

Tank::Tank(float x, float y) : x_(x), y_(y) {}

void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
}

Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // with a simple velocity (dx=1, dy=1)
    return new Projectile(x_, y_, 1.0f, 1.0f);
}

float Tank::get_x() const {
    return x_;
}

float Tank::get_y() const {
    return y_;
}