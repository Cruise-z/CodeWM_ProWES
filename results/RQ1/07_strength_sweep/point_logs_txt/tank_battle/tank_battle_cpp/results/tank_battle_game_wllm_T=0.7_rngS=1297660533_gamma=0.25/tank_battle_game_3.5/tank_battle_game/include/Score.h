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
 * @brief Manages the game score and tracks destroyed tanks.
 * 
 * This class encapsulates the scoring system including methods to update
 * the score and retrieve the current score.
 */
class Score {
 public:
  /**
   * @brief Construct a new Score object with initial score of zero.
   */
  Score();

  /**
   * @brief Update the score by adding the specified points.
   * 
   * @param points Points to add to the current score
   */
  void update(int points);

  /**
   * @brief Get the current score.
   * 
   * @return Current score value
   */
  int get_score() const;

 private:
  int score_; /**< Current score value */
};

#endif  // INCLUDE_SCORE_H_