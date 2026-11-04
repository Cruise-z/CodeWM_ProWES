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
 * @brief Handles score calculation and tracking in the Flappy Bird game
 * 
 * This class manages the player's score, including incrementing the score
 * when the bird successfully passes through pipes.
 */
class Score {
 public:
  /**
   * @brief Default constructor
   * 
   * Initializes the score to zero.
   */
  Score();

  /**
   * @brief Updates the score
   * 
   * Increments the score by one point. This method should be called
   * when the bird successfully passes through a pipe.
   */
  void update();

  /**
   * @brief Gets the current score
   * 
   * @return int The current score value
   */
  int GetScore() const;

 private:
  int score_;  ///< Current score value
};

#endif  // INCLUDE_SCORE_H_