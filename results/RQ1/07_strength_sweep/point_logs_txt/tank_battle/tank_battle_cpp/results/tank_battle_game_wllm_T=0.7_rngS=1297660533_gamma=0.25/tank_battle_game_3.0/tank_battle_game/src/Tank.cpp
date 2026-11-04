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

// Constructor implementation
Tank::Tank() 
    : x_(0.0f),
      y_(0.0f),
      angle_(0.0f),
      speed_(5.0f),
      health_(100) {}

// Move method implementation
void Tank::move() {
    // Simple movement logic: move forward in the current direction
    x_ += speed_ * cos(angle_);
    y_ += speed_ * sin(angle_);
}

// Fire method implementation
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position and orientation
    // In a real implementation, this would likely return a unique_ptr or similar
    // For simplicity, we'll return a raw pointer
    return new Projectile(x_, y_, angle_);
}