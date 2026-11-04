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
 * @brief Constructs a new Projectile object with default position.
 * @param x The initial x-coordinate of the projectile.
 * @param y The initial y-coordinate of the projectile.
 */
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Moves the projectile by the specified distance.
 * @param distance The distance to move the projectile.
 */
void Projectile::Move(int distance) {
  x_ += distance;
}

/**
 * @brief Checks for collision with another object.
 * @param other_x The x-coordinate of the other object.
 * @param other_y The y-coordinate of the other object.
 * @return True if there is a collision, false otherwise.
 */
bool Projectile::CheckCollision(int other_x, int other_y) const {
  return (x_ == other_x && y_ == other_y);
}

/**
 * @brief Gets the current position of the projectile.
 * @return The current position of the projectile.
 */
int Projectile::GetPosition() const {
  return x_;
}