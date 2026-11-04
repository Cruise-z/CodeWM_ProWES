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
 * @brief Manages the game score.
 * 
 * This class keeps track of the player's score and provides functionality
 * to update and retrieve the current score.
 */
class Score {
 public:
  /**
   * @brief Constructs a new Score object with initial score of zero.
   */
  Score();

  /**
   * @brief Updates the current score by adding the specified points.
   * 
   * @param points The number of points to add to the current score.
   */
  void update(int points);

  /**
   * @brief Gets the current score.
   * 
   * @return The current score.
   */
  int getPoints() const;

 private:
  int points_;  /**< The current score */
};

#endif  // INCLUDE_SCORE_H_