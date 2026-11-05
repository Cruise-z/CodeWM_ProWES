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

#include "Bird.h"

Bird::Bird() 
    : position_y_(300.0f),  // Default starting position
      velocity_y_(0.0f) {   // No initial vertical velocity
}

Bird::~Bird() = default;

void Bird::flap() {
  // When flapping, apply an upward force (negative velocity)
  velocity_y_ = -8.0f;  // Adjust this value to control flap strength
}

void Bird::fall() {
  // Apply gravity to the bird's velocity
  velocity_y_ += 0.5f;  // Gravity constant - adjust as needed
  
  // Update position based on velocity
  position_y_ += velocity_y_;
}

float Bird::GetPosition() const {
  return position_y_;
}