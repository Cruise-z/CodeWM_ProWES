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

Projectile::Projectile()
    : x_(0),
      y_(0),
      active_(false) {}

void Projectile::move() {
  // Simple movement logic - in a real implementation this would be more complex
  if (active_) {
    x_ += 1;
    y_ += 1;
  }
}

bool Projectile::check_collision() {
  // Simple collision detection - in a real implementation this would be more complex
  // For now, we'll assume collision occurs when projectile moves beyond a certain boundary
  if (active_ && (x_ > 100 || y_ > 100)) {
    active_ = false;
    return true;
  }
  return false;
}