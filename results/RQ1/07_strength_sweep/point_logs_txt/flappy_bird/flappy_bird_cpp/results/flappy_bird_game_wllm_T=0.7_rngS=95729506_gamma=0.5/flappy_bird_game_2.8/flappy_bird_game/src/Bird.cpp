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
 * @brief Construct a new Bird object
 */
Bird::Bird() : y_position_(300.0f), velocity_(0.0f) {}

/**
 * @brief Destroy the Bird object
 */
Bird::~Bird() = default;

/**
 * @brief Make the bird flap its wings
 * 
 * This method simulates the bird flapping its wings,
 * which causes it to move upward.
 */
void Bird::flap() {
    velocity_ = kFlapForce_;
}

/**
 * @brief Let the bird fall due to gravity
 * 
 * This method updates the bird's position based on gravity.
 */
void Bird::fall() {
    velocity_ += kGravity_;
    y_position_ += velocity_;
}