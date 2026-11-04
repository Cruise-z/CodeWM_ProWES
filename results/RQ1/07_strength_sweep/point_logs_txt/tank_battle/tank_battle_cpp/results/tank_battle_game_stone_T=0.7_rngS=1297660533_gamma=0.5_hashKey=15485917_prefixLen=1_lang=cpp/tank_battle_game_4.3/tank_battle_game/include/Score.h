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
/// @brief Interface for the Score system in the TankGame.

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

/// @brief Manages the scoring system for the game.
class Score {
 public:
  /// @brief Constructs a new Score instance with zero initial score.
  Score();

  /// @brief Updates the score based on the number of tanks destroyed.
  /// @param tanks_destroyed The number of tanks destroyed in the event.
  void update(int tanks_destroyed);

  /// @brief Gets the current score.
  /// @return The current score.
  int get_score() const;

 private:
  /// @brief The current score of the game.
  int score_;
};

#endif  // INCLUDE_SCORE_H_