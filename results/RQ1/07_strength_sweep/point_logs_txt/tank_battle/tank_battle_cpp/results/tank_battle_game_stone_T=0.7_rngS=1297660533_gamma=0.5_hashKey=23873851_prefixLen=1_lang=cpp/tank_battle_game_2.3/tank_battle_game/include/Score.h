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
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's current score and provides
 * functionality to update the score based on game events.
 */
class Score {
 public:
  /**
   * @brief Constructs a new Score object.
   * 
   * Initializes the score to zero.
   */
  Score();

  /**
   * @brief Updates the current score.
   * 
   * Adds the specified points to the current score.
   * 
   * @param points The number of points to add to the score.
   */
  void update(int points);

  /**
   * @brief Gets the current score.
   * 
   * Retrieves the current score value.
   * 
   * @return int The current score.
   */
  int get_score() const;

 private:
  int score_;  /**< The current score value. */
};

#endif  // INCLUDE_SCORE_H_