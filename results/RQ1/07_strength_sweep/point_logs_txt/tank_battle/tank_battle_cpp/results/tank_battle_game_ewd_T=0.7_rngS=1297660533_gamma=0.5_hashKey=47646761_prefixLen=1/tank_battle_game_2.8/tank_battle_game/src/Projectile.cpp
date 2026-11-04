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
 * @param initial_position The starting x-coordinate of the projectile
 */
Projectile::Projectile(int initial_position)
    : position_(initial_position) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one unit forward
 */
void Projectile::move() {
    position_ += 1;
}

/**
 * @brief Get the current position of the projectile
 * @return The x-coordinate of the projectile's position
 */
int Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile collides with an object at the specified position
 * @param target_position The x-coordinate of the target object
 * @return True if there is a collision, false otherwise
 */
bool Projectile::check_collision(int target_position) const {
    return position_ == target_position;
}