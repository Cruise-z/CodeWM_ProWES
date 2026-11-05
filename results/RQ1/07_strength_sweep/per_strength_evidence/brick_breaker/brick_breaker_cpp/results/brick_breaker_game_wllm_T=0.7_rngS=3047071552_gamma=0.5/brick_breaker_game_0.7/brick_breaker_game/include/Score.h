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
/// @brief Interface for the Score rule engine.

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

#include <string>

/// @brief Score class keeps track of the player's score and updates it based on game events.
class Score {
 public:
  /// @brief Constructs a new Score object with initial score of 0.
  Score();

  /// @brief Destroys the Score object.
  ~Score();

  /// @brief Updates the score when a brick is destroyed.
  /// @param points Points to add to the current score.
  void update(int points);

  /// @brief Gets the current score.
  /// @return Current score value.
  int getScore() const;

 private:
  // Score tracking
  int score_;  ///< Current score value.
};

#endif  // INCLUDE_SCORE_H_