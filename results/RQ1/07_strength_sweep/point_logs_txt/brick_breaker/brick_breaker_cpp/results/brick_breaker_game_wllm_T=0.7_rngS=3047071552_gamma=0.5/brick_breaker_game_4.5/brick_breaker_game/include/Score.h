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
 * This class encapsulates the score tracking functionality, allowing
 * for score updates and retrieval.
 */
class Score {
 public:
  /**
   * @brief Constructs a new Score object with initial score of 0.
   */
  Score();

  /**
   * @brief Updates the score.
   * 
   * Increases the score by the specified amount. This method should be
   * called when points are earned during gameplay.
   * 
   * @param points The number of points to add to the score.
   */
  void update(int points);

  /**
   * @brief Gets the current score.
   * 
   * @return int The current score.
   */
  int getScore() const;

 private:
  /** @brief The current score */
  int score_;
};

#endif  // INCLUDE_SCORE_H_