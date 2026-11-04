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

/**
 * @brief Score class handles scoring logic for the game.
 * 
 * This class manages the player's score, providing functionality to
 * initialize, update, and retrieve the current score value.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object.
   * 
   * Initializes the score to zero.
   */
  Score();

  /**
   * @brief Destroy the Score object.
   */
  ~Score();

  /**
   * @brief Get the current score value.
   * 
   * @return int The current score.
   */
  int getValue() const;

  /**
   * @brief Update the score by adding the specified points.
   * 
   * @param points The number of points to add to the current score.
   */
  void update(int points);

 private:
  int score_;  ///< Current score value
};

#endif  // INCLUDE_SCORE_H_