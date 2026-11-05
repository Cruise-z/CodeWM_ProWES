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
 * This class keeps track of the player's score and updates it based on
 * game events such as hitting targets.
 */
class Score {
 public:
  /**
   * @brief Constructs a new Score object with an initial score of zero.
   */
  Score();

  /**
   * @brief Updates the score based on whether a hit occurred.
   * 
   * @param hit true if a target was hit, false otherwise
   */
  void update(bool hit);

  /**
   * @brief Gets the current score.
   * 
   * @return Current score
   */
  int get_score() const;

 private:
  int score_;  ///< Current score of the player
};

#endif  // INCLUDE_SCORE_H_