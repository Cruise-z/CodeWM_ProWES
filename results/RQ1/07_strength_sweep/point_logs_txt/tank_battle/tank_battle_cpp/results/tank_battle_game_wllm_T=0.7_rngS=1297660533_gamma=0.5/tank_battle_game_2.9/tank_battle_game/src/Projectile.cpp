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
/// @brief Implementation file for the Projectile class.

#include "Projectile.h"
#include <cmath>

/// @brief Constructs a new Projectile instance.
/// @param x The initial x-coordinate of the projectile.
/// @param y The initial y-coordinate of the projectile.
/// @param direction The direction the projectile is traveling (in degrees).
Projectile::Projectile(float x, float y, float direction)
    : x_position_(x),
      y_position_(y),
      direction_(direction) {}

/// @brief Moves the projectile forward based on its current direction and speed.
void Projectile::move() {
  // Convert direction from degrees to radians
  const float radians = direction_ * M_PI / 180.0f;
  
  // Calculate new position based on speed and direction
  x_position_ += kSpeed * cosf(radians);
  y_position_ += kSpeed * sinf(radians);
}

/// @brief Checks if the projectile has collided with another object.
/// @param other_x X-coordinate of the other object.
/// @param other_y Y-coordinate of the other object.
/// @param radius Radius of the other object for collision detection.
/// @return True if a collision occurred, false otherwise.
bool Projectile::check_collision(float other_x, float other_y, float radius) const {
  // Calculate distance between projectile and other object
  const float dx = x_position_ - other_x;
  const float dy = y_position_ - other_y;
  const float distance_squared = dx * dx + dy * dy;
  
  // Compare with the sum of radii squared for collision detection
  const float radius_sum = radius + 5.0f; // Assuming projectile radius is 5.0f
  return distance_squared <= (radius_sum * radius_sum);
}