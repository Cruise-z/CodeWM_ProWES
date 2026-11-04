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
 * @brief Constructor for Bird
 * 
 * Initializes the bird with default properties.
 */
Bird::Bird() : y_(300.0f), velocity_(0.0f) {}

/**
 * @brief Make the bird flap
 * 
 * This method simulates the bird flapping its wings,
 * which causes it to move upward.
 */
void Bird::flap() {
    velocity_ = kFlapForce_;
}

/**
 * @brief Apply gravity to make the bird fall
 * 
 * This method updates the bird's position based on gravity
 * to simulate falling motion.
 */
void Bird::fall() {
    velocity_ += kGravity_;
    y_ += velocity_;
}

/**
 * @brief Get the bird's current Y position
 * 
 * @return float The current Y coordinate of the bird
 */
float Bird::getY() const {
    return y_;
}

/**
 * @brief Get the bird's current velocity
 * 
 * @return float The current vertical velocity of the bird
 */
float Bird::getVelocity() const {
    return velocity_;
}