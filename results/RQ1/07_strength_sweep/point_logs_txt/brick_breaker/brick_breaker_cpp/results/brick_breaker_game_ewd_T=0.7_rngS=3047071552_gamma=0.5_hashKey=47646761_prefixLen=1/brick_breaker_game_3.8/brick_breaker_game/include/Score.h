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
 * @brief Handles score tracking for the Pong game
 * 
 * This class manages the player's score, providing functionality to
 * initialize, update, and retrieve the current score.
 */
class Score {
 private:
  int score_;  ///< Current score of the player

 public:
  /**
   * @brief Construct a new Score object with initial score of 0
   * 
   * Initializes the score to zero when the game starts
   */
  Score();

  /**
   * @brief Destroy the Score object
   * 
   * Default destructor
   */
  ~Score() = default;

  /**
   * @brief Get the current score
   * 
   * @return int Current score value
   */
  int getScore() const;

  /**
   * @brief Update the score by adding points
   * 
   * Increases the current score by the specified amount
   * 
   * @param points Points to add to the current score
   */
  void update(int points);
};

#endif  // INCLUDE_SCORE_H_