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

// Default constructor
Bird::Bird() : y_position_(0.0f), velocity_(0.0f) {}

// Make the bird flap upward
void Bird::flap() {
  // When bird flaps, it gains upward velocity
  velocity_ = 5.0f;
}

// Let the bird fall due to gravity
void Bird::fall() {
  // Apply gravity to decrease velocity (negative because Y axis is typically upward)
  velocity_ -= 0.5f;
  
  // Update position based on velocity
  y_position_ += velocity_;
}

// Get the current y position of the bird
float Bird::get_y_position() const {
  return y_position_;
}

// Get the current velocity of the bird
float Bird::get_velocity() const {
  return velocity_;
}