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

// Constructor implementation
Tank::Tank(int x, int y) : x_(x), y_(y) {}

// Move method implementation
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

// Fire method implementation
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    return new Projectile(x_, y_);
}

// Get x coordinate
int Tank::get_x() const {
    return x_;
}

// Get y coordinate
int Tank::get_y() const {
    return y_;
}