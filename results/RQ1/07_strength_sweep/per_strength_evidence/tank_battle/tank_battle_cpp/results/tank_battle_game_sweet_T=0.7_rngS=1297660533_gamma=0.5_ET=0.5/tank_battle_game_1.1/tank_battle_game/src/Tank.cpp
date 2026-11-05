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
 * @brief Construct a new Tank object at the specified position
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * This method updates the tank's position based on its movement logic
 */
void Tank::move() {
    // Simple movement logic: move right by 10 units
    x_ += 10;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * Creates and returns a new projectile object that can be used for collision detection
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a projectile at the tank's current position with horizontal velocity
    return new Projectile(x_, y_, 5, 0);
}

/**
 * @brief Get the current x-coordinate of the tank
 * 
 * @return int The x-coordinate of the tank
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return int The y-coordinate of the tank
 */
int Tank::get_y() const {
    return y_;
}