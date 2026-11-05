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
 * @brief Constructs a new Bird object
 * 
 * Initializes the bird at the starting position with zero velocity.
 */
Bird::Bird() : y_position_(kInitialY), velocity_(0.0f) {}

/**
 * @brief Makes the bird flap upward
 * 
 * This method applies an upward impulse to the bird, simulating a flap.
 */
void Bird::flap() {
  velocity_ = kFlapImpulse;
}

/**
 * @brief Updates the bird's position based on gravity
 * 
 * Applies gravitational acceleration to the bird's velocity and updates its position.
 */
void Bird::fall() {
  velocity_ += kGravity;
  y_position_ += velocity_;
}

/**
 * @brief Gets the current y-position of the bird
 * 
 * @return float The y-coordinate of the bird's position
 */
float Bird::get_y_position() const {
  return y_position_;
}

/**
 * @brief Gets the current velocity of the bird
 * 
 * @return float The vertical velocity of the bird
 */
float Bird::get_velocity() const {
  return velocity_;
}