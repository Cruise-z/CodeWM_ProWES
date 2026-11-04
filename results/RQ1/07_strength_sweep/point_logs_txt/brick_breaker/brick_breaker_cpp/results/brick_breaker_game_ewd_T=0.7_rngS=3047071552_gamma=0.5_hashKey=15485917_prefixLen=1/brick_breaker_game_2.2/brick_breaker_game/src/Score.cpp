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
 * @brief Constructs a new Score object with initial score of 0
 * 
 * Initializes the score to zero.
 */
Score::Score() : points_(0) {}

/**
 * @brief Gets the current score
 * 
 * @return int Current score value
 */
int Score::getPoints() const {
    return points_;
}

/**
 * @brief Updates the score by adding the given points
 * 
 * Adds the specified number of points to the current score.
 * 
 * @param points Points to add to the score
 * @return std::string Status message indicating successful update
 */
std::string Score::update(int points) {
    points_ += points;
    return "Score updated successfully";
}