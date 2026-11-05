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
#include <cstdint>

/**
 * @brief Manages the player's score in the game
 * 
 * The Score class tracks and updates the player's score based on game events.
 * It provides methods for incrementing the score and retrieving the current
 * score value.
 */
class Score {
 private:
    std::uint32_t points_;  ///< Current score points

 public:
    /**
     * @brief Constructs a new Score object with zero points
     * 
     * Initializes the score to zero points.
     */
    Score();

    /**
     * @brief Gets the current score points
     * 
     * @return std::uint32_t The current score value
     */
    std::uint32_t getPoints() const;

    /**
     * @brief Updates the score by adding the specified points
     * 
     * This method adds the given number of points to the current score.
     * 
     * @param points Points to add to the current score
     * @return std::string Status message indicating successful update
     */
    std::string update(std::uint32_t points);
};

#endif  // INCLUDE_SCORE_H_