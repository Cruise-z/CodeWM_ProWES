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

/// @file include/Score.h
/// @brief Interface for the Score class that manages scoring in the TankGame.

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

#include <cstdint>

/// @brief Manages the scoring system for the game.
class Score {
 public:
  /// @brief Constructs a new Score instance with initial score of zero.
  Score();

  /// @brief Updates the score by adding the specified points.
  /// @param points The points to add to the current score.
  void update(int32_t points);

  /// @brief Gets the current score.
  /// @return The current score.
  int32_t get_score() const;

 private:
  /// @brief The current score.
  int32_t score_;
};

#endif  // INCLUDE_SCORE_H_