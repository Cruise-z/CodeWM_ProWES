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
/// @brief Implementation file for the Score class that handles scoring in the Pong game.

#include "Score.h"

/// @brief Constructs a new Score object with initial score of 0.
Score::Score() : points_(0) {}

/// @brief Updates the score by adding points.
/// @param points The number of points to add to the score.
void Score::update(std::int32_t points) {
  points_ += points;
}

/// @brief Gets the current score.
/// @return The current score.
std::int32_t Score::getPoints() const {
  return points_;
}