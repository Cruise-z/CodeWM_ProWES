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
 * @brief Handles score tracking in the Pong game
 * 
 * This class manages the player's score, providing functionality to update
 * the score and retrieve the current score value.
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
     * @brief Update the current score
     * 
     * Adds the specified points to the current score. The score cannot be negative.
     * 
     * @param points The number of points to add to the score
     * @return std::string Status message indicating the result of the update operation
     */
    std::string update(int32_t points);

    /**
     * @brief Get the current score
     * 
     * @return int32_t The current score value
     */
    int32_t getPoints() const;

 private:
    int32_t points_;  ///< The current score value
};

#endif  // INCLUDE_SCORE_H_