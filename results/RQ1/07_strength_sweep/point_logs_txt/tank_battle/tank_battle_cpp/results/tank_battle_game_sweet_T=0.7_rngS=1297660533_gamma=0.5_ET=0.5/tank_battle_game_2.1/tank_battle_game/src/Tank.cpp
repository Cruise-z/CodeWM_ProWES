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
#include <memory>

/**
 * @brief Construct a new Tank object at origin (0, 0).
 */
Tank::Tank() : position_(0, 0) {}

/**
 * @brief Construct a new Tank object at specified position.
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 */
Tank::Tank(int x, int y) : position_(x, y) {}

/**
 * @brief Destroy the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position.
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Get the current position of the tank.
 * 
 * @return Position Current position of the tank
 */
Position Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank's current position.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    return new Projectile(position_.x, position_.y);
}