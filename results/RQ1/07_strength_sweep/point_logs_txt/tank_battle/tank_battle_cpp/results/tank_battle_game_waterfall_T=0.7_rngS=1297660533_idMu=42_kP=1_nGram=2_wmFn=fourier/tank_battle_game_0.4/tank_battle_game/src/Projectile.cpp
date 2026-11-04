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
 */
Projectile::Projectile() : position_(0), velocity_(5), active_(true) {}

/**
 * @brief Move the projectile
 * 
 * This method handles the projectile's movement logic.
 */
void Projectile::move() {
    if (active_) {
        position_ += velocity_;
    }
}

/**
 * @brief Check for collision with other objects
 * 
 * This method determines whether the projectile has collided
 * with any other game objects.
 * 
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simplified collision logic - in a real game this would be more complex
    // For now, we'll assume collision occurs at a certain position threshold
    return position_ > 100; // Simple threshold for demonstration
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return int The x-position of the projectile
 */
int Projectile::get_position() const {
    return position_;
}