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
    : position_y_(kInitialYPosition),
      velocity_y_(0.0f) {}

void Bird::flap() {
  velocity_y_ = kFlapStrength;
}

void Bird::fall() {
  velocity_y_ += kGravity;
  
  // Apply terminal velocity
  if (velocity_y_ > kTerminalVelocity) {
    velocity_y_ = kTerminalVelocity;
  }
  
  position_y_ += velocity_y_;
}

float Bird::getPosition() const {
  return position_y_;
}