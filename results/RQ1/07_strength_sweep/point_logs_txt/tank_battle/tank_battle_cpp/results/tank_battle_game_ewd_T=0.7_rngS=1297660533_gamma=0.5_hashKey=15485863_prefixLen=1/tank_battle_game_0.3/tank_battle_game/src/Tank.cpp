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
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(int x, int y)
    : x_(x),
      y_(y) {}

/**
 * @brief Move the tank to a new position
 * 
 * @param new_x New x coordinate
 * @param new_y New y coordinate
 */
void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a projectile at the tank's current position
    return new Projectile(x_, y_);
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return Current x coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return Current y coordinate
 */
int Tank::get_y() const {
    return y_;
}