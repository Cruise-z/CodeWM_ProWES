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

#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero
 * 
 * Initializes the score to zero points.
 */
Score::Score() : points_(0) {}

/**
 * @brief Update the score by adding points
 * 
 * Adds the specified number of points to the current score.
 * 
 * @param points The number of points to add to the score
 * @return std::string Status message indicating the result of the update operation
 */
std::string Score::update(int points) {
    points_ += points;
    return "Score updated successfully";
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getPoints() const {
    return points_;
}