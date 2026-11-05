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
 * @brief Tracks and updates the player's score in the Flappy Bird game
 * 
 * This class manages the scoring logic, including incrementing the score
 * when the bird successfully passes through pipes.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object
   * 
   * Initializes the score to zero.
   */
  Score();

  /**
   * @brief Update the score
   * 
   * This method increments the score by one point.
   * Typically called when the bird successfully passes through a pipe.
   */
  void update();

  /**
   * @brief Get the current score value
   * 
   * @return int The current score
   */
  int get_value() const;

 private:
  int score_;  ///< Current score value
};

#endif  // INCLUDE_SCORE_H_