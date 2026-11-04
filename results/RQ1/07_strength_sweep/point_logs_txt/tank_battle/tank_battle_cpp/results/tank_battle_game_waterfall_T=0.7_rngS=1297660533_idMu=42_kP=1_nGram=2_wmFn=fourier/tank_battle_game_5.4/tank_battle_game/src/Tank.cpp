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
#include <utility>

/**
 * @brief Construct a new Tank object at position (0, 0)
 */
Tank::Tank() : position_(std::make_pair(0, 0)) {}

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Tank::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

/**
 * @brief Get the current position of the tank
 * 
 * @return std::pair<int, int> Current position as (x, y)
 */
std::pair<int, int> Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() const {
    return new Projectile(position_.first, position_.second);
}