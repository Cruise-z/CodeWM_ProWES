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

// Default constructor
Tank::Tank() : x_(0), y_(0), direction_(0) {}

// Move the tank
void Tank::move() {
  // In a real implementation, this would update the tank's position
  // For now, we'll just print a message to indicate the action
  // In a more complete implementation, this might update x_ and y_
  // based on direction_ and some speed value
}

// Fire a projectile
void Tank::fire() {
  // In a real implementation, this would create and launch a projectile
  // For now, we'll just print a message to indicate the action
}