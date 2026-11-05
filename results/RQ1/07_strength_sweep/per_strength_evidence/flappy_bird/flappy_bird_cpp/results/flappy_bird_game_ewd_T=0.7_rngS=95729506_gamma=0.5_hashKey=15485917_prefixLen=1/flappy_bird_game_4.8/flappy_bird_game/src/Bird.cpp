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

/**
 * @brief Constructs a new Bird object.
 * 
 * Initializes the bird with default properties including position and velocity.
 */
Bird::Bird() : y_position_(0.0f), velocity_(0.0f) {}

/**
 * @brief Makes the bird flap its wings.
 * 
 * This method applies an upward force to the bird, causing it to rise
 * when flapping occurs.
 */
void Bird::flap() {
  // Apply upward velocity when flapping
  velocity_ = -10.0f;
}

/**
 * @brief Updates the bird's position based on gravity and velocity.
 * 
 * This method simulates the natural falling motion of the bird due to gravity.
 */
void Bird::fall() {
  // Apply gravity to decrease velocity
  velocity_ += 0.5f;
  
  // Update position based on velocity
  y_position_ += velocity_;
}

/**
 * @brief Gets the current y-position of the bird.
 * 
 * @return float The y-coordinate of the bird's position.
 */
float Bird::get_y_position() const {
  return y_position_;
}