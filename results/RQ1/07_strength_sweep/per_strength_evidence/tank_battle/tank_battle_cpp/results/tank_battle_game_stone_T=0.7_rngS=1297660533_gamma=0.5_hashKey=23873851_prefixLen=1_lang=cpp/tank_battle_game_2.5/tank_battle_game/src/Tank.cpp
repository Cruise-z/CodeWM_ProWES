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
 * @brief Constructs a new Tank object with default position.
 */
Tank::Tank() : position_(0) {}

/**
 * @brief Moves the tank by the specified distance.
 * @param distance The distance to move the tank.
 */
void Tank::Move(int distance) {
  position_ += distance;
}

/**
 * @brief Fires a projectile from the tank.
 * @return A pointer to the newly created projectile.
 */
Projectile* Tank::Fire() {
  // Create a new projectile at the tank's current position
  return new Projectile(position_, 0);
}

/**
 * @brief Gets the current position of the tank.
 * @return The current position of the tank.
 */
int Tank::GetPosition() const {
  return position_;
}