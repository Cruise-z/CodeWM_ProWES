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
/// @brief Implementation of the Score rule class.

#include "Score.h"
#include <iostream>

/// @brief Default constructor for Score.
/// Initializes the score to zero.
Score::Score() : score_(0) {}

/// @brief Default destructor for Score.
Score::~Score() {}

/// @brief Updates the score based on the game event.
/// @return String indicating the result of the update operation.
std::string Score::update() {
  score_ += 10;  // Increment score by 10 points
  return "Score updated";
}

/// @brief Gets the current score.
/// @return The current score value.
std::int32_t Score::getScore() const {
  return score_;
}

/// @brief Resets the score to zero.
void Score::reset() {
  score_ = 0;
}