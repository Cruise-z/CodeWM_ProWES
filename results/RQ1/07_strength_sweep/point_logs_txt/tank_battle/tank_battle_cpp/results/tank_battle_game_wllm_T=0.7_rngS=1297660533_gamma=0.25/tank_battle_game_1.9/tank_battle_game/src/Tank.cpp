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

/**
 * @brief Constructs a new Tank instance at position (0, 0).
 */
Tank::Tank() : position_{0, 0} {}

/**
 * @brief Constructs a new Tank instance at the specified position.
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(int x, int y) : position_{x, y} {}

/**
 * @brief Moves the tank to a new position.
 * 
 * @param x The new x-coordinate
 * @param y The new y-coordinate
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Fires a projectile from the current tank position.
 * 
 * @return A pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    return new Projectile(position_.x, position_.y);
}

/**
 * @brief Gets the current position of the tank.
 * 
 * @return A struct containing the x and y coordinates
 */
Tank::Position Tank::get_position() const {
    return position_;
}