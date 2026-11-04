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

#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 * @param vel_x Velocity in x-direction
 * @param vel_y Velocity in y-direction
 */
Projectile::Projectile(int x, int y, int vel_x, int vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

/**
 * @brief Move the projectile based on its velocity
 */
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

/**
 * @brief Check if the projectile has collided with a target
 * 
 * @param target_x X-coordinate of the target
 * @param target_y Y-coordinate of the target
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision(int target_x, int target_y) {
    return (x_ == target_x && y_ == target_y);
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return int Current x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return int Current y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}