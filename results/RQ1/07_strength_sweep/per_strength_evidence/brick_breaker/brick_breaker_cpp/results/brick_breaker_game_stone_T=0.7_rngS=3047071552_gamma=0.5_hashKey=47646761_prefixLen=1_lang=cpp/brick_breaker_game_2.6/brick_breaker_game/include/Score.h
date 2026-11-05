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
 * This class encapsulates the state and behavior of the game score,
 * including updating and retrieving the current score.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object with initial score of zero.
   */
  Score();

  /**
   * @brief Get the current score.
   * 
   * @return int The current score.
   */
  int getPoints() const;

  /**
   * @brief Update the score by adding points.
   * 
   * @param points The number of points to add to the score.
   */
  void update(int points);

 private:
  int points_;  ///< The current score.
};

#endif  // INCLUDE_SCORE_H_