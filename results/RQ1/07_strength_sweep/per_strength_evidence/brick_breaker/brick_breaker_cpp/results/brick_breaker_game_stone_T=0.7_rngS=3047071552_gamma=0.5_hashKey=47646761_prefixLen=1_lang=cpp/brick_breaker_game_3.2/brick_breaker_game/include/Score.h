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

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

/// @brief Score class handles scoring logic for the game
class Score {
 public:
  /// @brief Default constructor initializes score to zero
  Score();

  /// @brief Update the score based on a destroyed brick
  /// @param brick Brick that was destroyed
  void update(const Brick& brick);

  /// @brief Get the current score
  /// @return int representing the current score
  int getScore() const;

 private:
  /// @brief Current score of the player
  int score_;
};

#endif  // INCLUDE_SCORE_H_