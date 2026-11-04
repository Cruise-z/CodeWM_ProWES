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
 * @param x Initial x coordinate of the projectile
 * @param y Initial y coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y),
      active_(true) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() {}

/**
 * @brief Move the projectile
 * 
 * This method handles the projectile's movement logic. The implementation
 * defines how the projectile moves within the game world.
 */
void Projectile::move() {
    // Simple movement logic - move upward by 1 unit
    y_ -= 1;
}

/**
 * @brief Check for collision with other objects
 * 
 * This method determines if the projectile has collided with any other
 * game entities such as tanks or obstacles.
 * 
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision logic - consider collision if projectile goes off screen
    // In a real game, this would check against other entities
    return (y_ < 0 || y_ > 100 || x_ < 0 || x_ > 100);
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return int The x coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return int The y coordinate
 */
int Projectile::get_y() const {
    return y_;
}