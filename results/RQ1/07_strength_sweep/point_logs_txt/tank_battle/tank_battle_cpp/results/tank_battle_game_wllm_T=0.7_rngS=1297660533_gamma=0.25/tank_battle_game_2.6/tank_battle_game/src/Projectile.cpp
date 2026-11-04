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

// Constructor implementation
Projectile::Projectile() : position_(0.0), velocity_(0.0) {}

// Move method implementation - updates the projectile's internal state to reflect movement
void Projectile::move() {
    // In a real implementation, this would update the projectile's position based on velocity
    // For now, we're keeping it minimal as per the design
    position_ += velocity_;
}

// Check collision method implementation - determines if a collision occurred
bool Projectile::check_collision() {
    // In a real implementation, this would check for collisions with other game objects
    // For now, we're keeping it minimal as per the design
    // Return false to indicate no collision for now
    return false;
}