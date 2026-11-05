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

/**
 * @brief Construct a new Tank object at origin (0, 0)
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x-coordinate
 * @param y New y-coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current x-coordinate of the tank
 * 
 * @return int Current x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return int Current y-coordinate
 */
int Tank::get_y() const {
    return y_;
}

/**
 * @brief Fire a projectile from the tank's position
 * 
 * @param direction_x Direction vector x-component
 * @param direction_y Direction vector y-component
 */
void Tank::fire(int direction_x, int direction_y) {
    // In a more complete implementation, this would create a projectile
    // For now, we'll just print a message to indicate firing
    (void)direction_x;  // Unused parameter warning suppression
    (void)direction_y;  // Unused parameter warning suppression
}