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

/// @file src/Projectile.cpp
/// @brief Implementation of the Projectile entity in the tank game.

#include "Projectile.h"

/// @brief Constructs a new Projectile instance at position (0, 0) with velocity (0, 0).
Projectile::Projectile() : x_(0), y_(0), vel_x_(0), vel_y_(0) {}

/// @brief Constructs a new Projectile instance at the specified position with specified velocity.
/// @param x The initial x coordinate.
/// @param y The initial y coordinate.
/// @param vel_x The x component of the velocity.
/// @param vel_y The y component of the velocity.
Projectile::Projectile(int x, int y, int vel_x, int vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

/// @brief Moves the projectile according to its velocity.
void Projectile::move() {
  x_ += vel_x_;
  y_ += vel_y_;
}

/// @brief Checks if the projectile has collided with another entity.
/// @return True if collision occurred, false otherwise.
bool Projectile::check_collision() {
  // For this simple implementation, we'll assume a collision occurs if the projectile
  // has moved beyond a certain boundary (e.g., 100 units in any direction)
  // In a real game, this would involve more complex collision detection logic
  return (x_ > 100 || x_ < -100 || y_ > 100 || y_ < -100);
}

/// @brief Gets the current x coordinate of the projectile.
/// @return The x coordinate.
int Projectile::get_x() const {
  return x_;
}

/// @brief Gets the current y coordinate of the projectile.
/// @return The y coordinate.
int Projectile::get_y() const {
  return y_;
}