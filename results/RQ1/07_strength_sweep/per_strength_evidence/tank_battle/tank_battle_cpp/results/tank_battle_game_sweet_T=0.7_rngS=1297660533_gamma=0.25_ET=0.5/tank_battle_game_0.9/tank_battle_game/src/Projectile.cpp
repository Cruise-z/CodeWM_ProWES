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
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(float x, float y)
    : x_(x), y_(y) {}

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param x The new x-coordinate
 * @param y The new y-coordinate
 */
void Projectile::move(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Moves the projectile by a relative amount.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move_by(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Checks if this projectile collides with a given tank.
 * 
 * @param tank_x The x-coordinate of the tank to check against
 * @param tank_y The y-coordinate of the tank to check against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(float tank_x, float tank_y) const {
    // Simple point-to-point collision detection
    return (x_ == tank_x && y_ == tank_y);
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}