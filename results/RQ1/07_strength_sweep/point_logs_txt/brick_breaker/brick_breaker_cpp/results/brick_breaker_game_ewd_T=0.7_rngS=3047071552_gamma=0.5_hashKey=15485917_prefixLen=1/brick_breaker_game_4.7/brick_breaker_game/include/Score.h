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
 * This class encapsulates the score tracking functionality, allowing points
 * to be added and retrieved. It provides a simple interface for updating
 * and querying the current score.
 */
class Score {
 private:
    int points_;  ///< Current score points

 public:
    /**
     * @brief Construct a new Score object with initial score of zero
     * 
     * Initializes the score to zero points.
     */
    Score();

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points Points to add to the score
     * @return std::string Status message
     */
    std::string update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score points
     */
    int getPoints() const;
};

#endif  // INCLUDE_SCORE_H_