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
 * @brief Tracks the score in the Flappy Bird game.
 * 
 * This class encapsulates the scoring logic, including incrementing
 * the score when the bird passes through pipes.
 */
class Score {
 public:
  /**
   * @brief Constructs a new Score object.
   */
  Score();
  
  /**
   * @brief Updates the score based on game events.
   * 
   * This method should be called each frame to update the score
   * when appropriate (e.g., when the bird passes through a pipe).
   */
  void update();
  
  /**
   * @brief Gets the current score.
   * 
   * @return The current score as an integer.
   */
  int get_score() const;

 private:
  int score_;  ///< The current score of the game
};

#endif  // INCLUDE_SCORE_H_