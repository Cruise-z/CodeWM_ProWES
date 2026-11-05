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
 * @brief Manages the player's score in the Pong game
 * 
 * This class keeps track of the current score and provides functionality
 * to update the score based on game events.
 */
class Score {
 public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Update the score by adding points
     * 
     * Increases the current score by the specified amount.
     * 
     * @param points Points to add to the current score
     * @return std::string Status message indicating the result of the update operation
     */
    std::string update(int32_t points);

    /**
     * @brief Get the current score
     * 
     * @return int32_t Current score value
     */
    int32_t getPoints() const;

 private:
    int32_t points_;  ///< Current score value
};

#endif  // INCLUDE_SCORE_H_