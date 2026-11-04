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
 * @brief Represents the scoring system in the Flappy Bird game
 * 
 * This class handles the logic for updating and maintaining the player's score
 * as they successfully navigate through pipes.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object
   */
  Score();

  /**
   * @brief Update the score when the bird passes through a pipe
   * 
   * This method increments the score when the player successfully navigates
   * the bird through a pipe pair
   */
  void update();

  /**
   * @brief Get the current score
   * 
   * @return int The current score value
   */
  int get_score() const;

 private:
  int score_;  ///< The current score value
};

#endif  // INCLUDE_SCORE_H_