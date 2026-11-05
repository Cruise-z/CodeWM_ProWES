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
#include <cmath>

Tank::Tank(float x, float y)
    : x_(x), y_(y) {}

float Tank::get_x() const {
    return x_;
}

float Tank::get_y() const {
    return y_;
}

void Tank::move(float delta_x, float delta_y) {
    x_ += delta_x;
    y_ += delta_y;
}

Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // The projectile moves in the direction the tank is facing
    // For simplicity, we'll assume the tank fires in the positive x direction
    return new Projectile(x_, y_);
}