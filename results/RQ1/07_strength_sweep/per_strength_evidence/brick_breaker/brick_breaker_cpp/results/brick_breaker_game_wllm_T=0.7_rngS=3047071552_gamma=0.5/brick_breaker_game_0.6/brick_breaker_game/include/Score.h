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
#include <cstdint>

/// @brief Score class handles updating and tracking the player's score.
class Score {
 public:
  /// @brief Default constructor for Score.
  Score();

  /// @brief Default destructor for Score.
  ~Score();

  /// @brief Updates the score based on the game event.
  /// @return String indicating the result of the update operation.
  std::string update();

  /// @brief Gets the current score.
  /// @return The current score value.
  std::int32_t getScore() const;

  /// @brief Resets the score to zero.
  void reset();

 private:
  /// @brief The current score value.
  std::int32_t score_;
};

#endif  // INCLUDE_SCORE_H_