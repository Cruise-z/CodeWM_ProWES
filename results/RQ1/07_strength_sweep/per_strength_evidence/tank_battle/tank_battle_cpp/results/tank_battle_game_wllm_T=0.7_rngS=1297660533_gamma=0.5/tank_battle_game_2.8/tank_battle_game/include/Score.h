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
/// This file declares the Score class which manages the game score and tracks
/// the number of tanks destroyed.

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

/// @brief Manages the game score and tracks the number of tanks destroyed.
/// This class encapsulates the scoring rules and logic for the tank game.
class Score {
 public:
  /// @brief Constructs a new Score instance with initial score of zero.
  Score();

  /// @brief Updates the score.
  /// This method implements the scoring logic, typically increasing the score
  /// when a tank is destroyed.
  void update();

  /// @brief Gets the current score.
  /// @return The current score as an integer.
  int get_score() const;

  /// @brief Gets the number of tanks destroyed.
  /// @return The number of tanks destroyed as an integer.
  int get_tanks_destroyed() const;

 private:
  /// @brief The current score.
  int score_;

  /// @brief The number of tanks destroyed.
  int tanks_destroyed_;
};

#endif  // INCLUDE_SCORE_H_