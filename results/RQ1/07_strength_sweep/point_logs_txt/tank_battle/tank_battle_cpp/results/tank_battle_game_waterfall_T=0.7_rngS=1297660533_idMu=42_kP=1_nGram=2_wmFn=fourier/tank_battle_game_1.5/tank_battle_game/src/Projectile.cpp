/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Projectile.h"

// Default constructor initializes projectile at position (0, 0) and sets it as active
Projectile::Projectile() : position_(0, 0), active_(true) {}

// Constructor with initial position
Projectile::Projectile(int x, int y) : position_(x, y), active_(true) {}

// Move the projectile one step forward
// Assumes default movement is to the right (increasing x)
void Projectile::move() {
    if (active_) {
        position_.first += 1;  // Move right by 1 unit
    }
}

// Get current projectile position
std::pair<int, int> Projectile::get_position() const {
    return position_;
}

// Check if projectile has collided with something
bool Projectile::check_collision(int target_x, int target_y) const {
    if (!active_) {
        return false;
    }
    
    return (position_.first == target_x && position_.second == target_y);
}

// Mark projectile as inactive (e.g., after hitting a target)
void Projectile::deactivate() {
    active_ = false;
}

// Check if projectile is still active
bool Projectile::is_active() const {
    return active_;
}