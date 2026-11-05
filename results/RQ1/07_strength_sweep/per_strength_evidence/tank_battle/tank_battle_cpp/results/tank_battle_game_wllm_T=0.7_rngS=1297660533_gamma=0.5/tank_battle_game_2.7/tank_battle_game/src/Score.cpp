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

/// @file src/Score.cpp
/// @brief Implementation file for the Score class.
/// This file contains the implementation of the Score class which manages
/// the game score and tracks the number of tanks destroyed.

#include "Score.h"

/// @brief Constructs a new Score instance with initial score of zero.
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {}

/// @brief Updates the score.
/// This method implements the scoring logic, typically increasing the score
/// when a tank is destroyed.
void Score::update() {
  // Increment the number of tanks destroyed
  tanks_destroyed_++;
  
  // Increase the score by 10 points for each tank destroyed
  // This is a simple scoring rule that can be easily modified
  score_ += 10;
}

/// @brief Gets the current score.
/// @return The current score as an integer.
int Score::get_score() const {
  return score_;
}

/// @brief Gets the number of tanks destroyed.
/// @return The number of tanks destroyed as an integer.
int Score::get_tanks_destroyed() const {
  return tanks_destroyed_;
}