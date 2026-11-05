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
/// @brief Interface for the Score rule class.

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

#include <string>

/// @brief Score class handles updating and tracking the player's score.
class Score {
 public:
  /// @brief Constructs a new Score object with initial score of 0.
  Score();

  /// @brief Destroys the Score object.
  ~Score();

  /// @brief Updates the score by adding points.
  /// @param points The number of points to add to the score.
  void update(int points);

  /// @brief Gets the current score.
  /// @return The current score.
  int getPoints() const;

 private:
  // Score tracking
  int points_;  ///< Current score of the player
};

#endif  // INCLUDE_SCORE_H_