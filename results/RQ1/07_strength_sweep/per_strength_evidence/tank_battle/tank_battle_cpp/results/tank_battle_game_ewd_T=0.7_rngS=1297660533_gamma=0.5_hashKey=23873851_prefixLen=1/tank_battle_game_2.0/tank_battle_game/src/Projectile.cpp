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

// Default constructor
Projectile::Projectile() 
    : x_(0), 
      y_(0), 
      velocity_x_(0), 
      velocity_y_(0) {}

// Move the projectile
void Projectile::move() {
  // Update position based on velocity
  x_ += velocity_x_;
  y_ += velocity_y_;
}

// Check collision with targets
bool Projectile::check_collision() {
  // In a real implementation, this would check if the projectile
  // has collided with a target. For now, we'll simulate a collision
  // with a fixed condition for testing purposes.
  // A real implementation might check against a list of targets
  // or use a more sophisticated collision detection algorithm.
  return (x_ > 100 && y_ > 100);  // Simple collision condition for demo
}