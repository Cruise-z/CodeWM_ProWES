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
 * @brief Handles score tracking and updating logic
 * 
 * This class provides methods to manage the player's score in the Pong game,
 * including incrementing points and retrieving the current score.
 */
class Score {
 public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a brick is destroyed
     * 
     * This method increments the score by a fixed amount when a brick is hit
     * and destroyed by the ball.
     * 
     * @return std::string Status message of the update operation
     */
    std::string update();

    /**
     * @brief Get the current score
     * 
     * @return std::uint32_t The current score value
     */
    std::uint32_t getScore() const;

 private:
    std::uint32_t score_;  ///< Current score value
};

#endif  // INCLUDE_SCORE_H_