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

// Constructor initializes bird at starting position
Bird::Bird() : y_position_(0.0f), velocity_(0.0f) {}

// Make the bird flap upward
void Bird::flap() {
  // Flap imparts an upward velocity
  velocity_ = -8.0f;
}

// Apply gravity to make the bird fall
void Bird::fall() {
  // Apply gravity effect
  velocity_ += 0.5f;
  y_position_ += velocity_;
  
  // Ensure bird doesn't go above screen top (optional boundary check)
  if (y_position_ < 0.0f) {
    y_position_ = 0.0f;
    velocity_ = 0.0f;
  }
}

// Get the current y-position of the bird
float Bird::get_y_position() const {
  return y_position_;
}