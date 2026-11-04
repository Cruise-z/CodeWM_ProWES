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

/// @file Score.h
/// @brief Header file for the Score class that manages scoring in the Flappy Bird game.

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

/// @brief Class responsible for tracking and updating the player's score in the Flappy Bird game.
class Score {
 public:
  /// @brief Constructs a new Score object with an initial score of zero.
  Score();

  /// @brief Updates the score, typically called when the bird passes through a pipe.
  void update();

  /// @brief Gets the current score.
  /// @return The current score as an integer.
  int get_score() const;

 private:
  /// @brief The current score of the player.
  int score_;
};

#endif  // INCLUDE_SCORE_H_