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
#include <iostream>

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : has_collided_(false) {
    std::cout << "Projectile created\n";
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() {
    std::cout << "Projectile destroyed\n";
}

/**
 * @brief Move the projectile
 * 
 * This method handles the projectile's movement logic.
 */
void Projectile::move() {
    std::cout << "Projectile moving\n";
    // In a more complex implementation, this would update projectile position
}

/**
 * @brief Check for collision
 * 
 * This method determines if the projectile has collided with something.
 * 
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision() {
    // In a more complex implementation, this would check for actual collisions
    // For now, we'll simulate a random collision
    static bool collision_occurred = false;
    collision_occurred = !collision_occurred;  // Alternate collision state
    has_collided_ = collision_occurred;
    return has_collided_;
}