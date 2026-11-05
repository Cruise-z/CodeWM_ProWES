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
 * @brief Keeps track of the player's score in the Pong game
 * 
 * This class manages the scoring system, allowing points to be added
 * and the current score to be retrieved.
 */
class Score {
 public:
    /**
     * @brief Constructs a new Score object with initial score of zero
     * 
     * Initializes the score counter to zero points.
     */
    Score();

    /**
     * @brief Updates the score by adding the specified points
     * 
     * Increases the current score by the given amount. This method
     * can be called when the player scores points by hitting a brick.
     * 
     * @param points Number of points to add to the current score
     * @return std::string Status message indicating the result of the update operation
     */
    std::string update(int points);

    /**
     * @brief Gets the current score
     * 
     * Returns the total number of points accumulated by the player so far.
     * 
     * @return int The current score
     */
    int getPoints() const;

 private:
    int points_;  ///< Current score accumulated by the player
};

#endif  // INCLUDE_SCORE_H_