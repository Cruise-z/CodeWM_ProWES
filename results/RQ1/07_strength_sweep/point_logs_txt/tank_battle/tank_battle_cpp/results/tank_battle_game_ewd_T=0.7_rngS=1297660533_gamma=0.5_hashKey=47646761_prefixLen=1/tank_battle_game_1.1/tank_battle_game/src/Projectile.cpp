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
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * 
 * @param x New x-coordinate
 * @param y New y-coordinate
 */
void Projectile::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the projectile one step forward
 * 
 * This method moves the projectile in its current direction by one unit.
 */
void Projectile::move() {
    // For simplicity, we'll just move the projectile one unit forward in the x-direction
    x_++;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true If the projectile and tank occupy the same position
 * @return false If the projectile and tank are at different positions
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return int X-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return int Y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}