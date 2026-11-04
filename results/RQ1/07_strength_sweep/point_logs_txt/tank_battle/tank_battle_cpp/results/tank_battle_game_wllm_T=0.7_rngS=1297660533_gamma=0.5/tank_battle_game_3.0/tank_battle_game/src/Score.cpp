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
/// This file contains the implementation of the scoring system logic.

#include "Score.h"

/// @brief Constructs a new Score instance with initial score of 0.
/// Initializes the score to zero.
Score::Score() : score_(0) {}

/// @brief Updates the score, typically when a tank is destroyed.
/// Increments the score by 1.
void Score::update() {
  score_++;
}

/// @brief Gets the current score.
/// @return The current score as an integer.
int Score::get_score() const {
  return score_;
}