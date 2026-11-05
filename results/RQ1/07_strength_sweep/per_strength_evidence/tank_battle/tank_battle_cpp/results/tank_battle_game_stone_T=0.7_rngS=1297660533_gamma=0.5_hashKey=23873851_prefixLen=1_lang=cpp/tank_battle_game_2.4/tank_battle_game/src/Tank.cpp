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

Tank::Tank()
    : x_position_(0),
      y_position_(0),
      health_(100) {}

void Tank::move() {
  // In a real implementation, this would update the tank's position
  // For now, we'll just increment the position
  x_position_++;
  y_position_++;
}

class Projectile* Tank::fire() {
  // In a real implementation, this would create and return a new projectile
  // For now, we'll just return nullptr to indicate no projectile was fired
  return nullptr;
}