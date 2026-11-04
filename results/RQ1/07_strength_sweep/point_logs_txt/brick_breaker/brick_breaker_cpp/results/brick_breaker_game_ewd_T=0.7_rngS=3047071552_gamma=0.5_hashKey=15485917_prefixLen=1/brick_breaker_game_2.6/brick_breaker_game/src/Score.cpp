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
 * @brief Constructs a new Score object with zero points
 * 
 * Initializes the score to zero points.
 */
Score::Score()
    : points_(0) {}

/**
 * @brief Gets the current score points
 * 
 * @return std::uint32_t The current score value
 */
std::uint32_t Score::getPoints() const {
    return points_;
}

/**
 * @brief Updates the score by adding the specified points
 * 
 * This method adds the given number of points to the current score.
 * 
 * @param points Points to add to the current score
 * @return std::string Status message indicating successful update
 */
std::string Score::update(std::uint32_t points) {
    points_ += points;
    return "Score updated successfully";
}