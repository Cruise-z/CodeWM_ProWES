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
/// @brief Header file for the Score class.
/// This file declares the interface for the scoring system.

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

/// @brief Scoring system class that keeps track of the player's score
/// and the number of tanks destroyed.
class Score {
 public:
  /// @brief Constructs a new Score instance with initial score of 0.
  Score();

  /// @brief Updates the score, typically when a tank is destroyed.
  void update();

  /// @brief Gets the current score.
  /// @return The current score as an integer.
  int get_score() const;

 private:
  /// @brief The current score.
  int score_;
};

#endif  // INCLUDE_SCORE_H_