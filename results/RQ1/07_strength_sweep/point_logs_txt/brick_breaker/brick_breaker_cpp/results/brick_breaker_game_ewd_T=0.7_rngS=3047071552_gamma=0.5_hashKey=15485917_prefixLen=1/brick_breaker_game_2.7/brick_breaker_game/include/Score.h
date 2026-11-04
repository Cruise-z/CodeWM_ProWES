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

#include <string>

/**
 * @brief Manages the player's score in the Pong game
 * 
 * The Score class keeps track of the player's current score and provides
 * methods for updating and retrieving the score.
 */
class Score {
 public:
    /**
     * @brief Constructs a new Score object with initial score of 0
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Updates the player's score by adding the specified points
     * 
     * Adds the given number of points to the current score.
     * 
     * @param points The number of points to add to the score
     * @return std::string Status message indicating result of update operation
     */
    std::string update(int points);

    /**
     * @brief Gets the current player's score
     * 
     * @return int The current score
     */
    int getPoints() const;

 private:
    int points_;  ///< Current score of the player
};

#endif  // INCLUDE_SCORE_H_