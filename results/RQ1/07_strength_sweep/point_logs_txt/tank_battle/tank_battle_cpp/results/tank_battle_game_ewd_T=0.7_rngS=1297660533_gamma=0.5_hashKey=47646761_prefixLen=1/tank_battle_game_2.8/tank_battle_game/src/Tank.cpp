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

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() : position_(0) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank by the specified delta
 * @param delta The amount to move the tank (positive = right, negative = left)
 */
void Tank::move(int delta) {
    position_ += delta;
}

/**
 * @brief Get the current position of the tank
 * @return The x-coordinate of the tank's position
 */
int Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank
 * @return Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    return new Projectile(position_);
}