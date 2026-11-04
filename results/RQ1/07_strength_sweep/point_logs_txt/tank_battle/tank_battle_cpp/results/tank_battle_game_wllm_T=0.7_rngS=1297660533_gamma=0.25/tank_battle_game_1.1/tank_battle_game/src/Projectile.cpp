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
#include "Tank.h"

/**
 * @brief Construct a new Projectile object at given position
 * @param x X coordinate of projectile position
 * @param y Y coordinate of projectile position
 */
Projectile::Projectile(int x, int y)
    : x_(x), y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Projectile::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Check if this projectile collides with a tank
 * @param tank Tank to check collision against
 * @return True if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x coordinate of the projectile
 * @return X coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * @return Y coordinate
 */
int Projectile::get_y() const {
    return y_;
}