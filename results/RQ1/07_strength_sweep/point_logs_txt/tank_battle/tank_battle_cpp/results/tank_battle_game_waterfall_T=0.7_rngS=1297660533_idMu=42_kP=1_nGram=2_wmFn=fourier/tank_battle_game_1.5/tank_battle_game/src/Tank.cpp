/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Tank.h"

// Default constructor initializes tank at position (0, 0)
Tank::Tank() : position_(0, 0) {}

// Move the tank to a new position
void Tank::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

// Get current tank position
std::pair<int, int> Tank::get_position() const {
    return position_;
}

// Fire a projectile from the tank's current position
Projectile Tank::fire() const {
    return Projectile(position_.first, position_.second);
}