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
/// @brief Header file for the Score class that handles scoring in the Pong game.

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

#include <string>
#include <cstdint>

/// @brief The Score class handles scoring in the Pong game.
class Score {
 public:
  /// @brief Constructs a new Score object with initial score of 0.
  Score();

  /// @brief Updates the score by adding points.
  /// @param points The number of points to add to the score.
  void update(std::int32_t points);

  /// @brief Gets the current score.
  /// @return The current score.
  std::int32_t getPoints() const;

 private:
  /// @brief The current score.
  std::int32_t points_;
};

#endif  // INCLUDE_SCORE_H_