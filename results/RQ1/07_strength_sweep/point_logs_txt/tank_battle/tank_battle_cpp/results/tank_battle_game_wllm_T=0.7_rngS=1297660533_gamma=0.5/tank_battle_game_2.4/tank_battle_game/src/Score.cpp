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
 * @brief Constructs a new Score instance with initial score of zero.
 * 
 * Initializes the scoring system with a default score of 0.
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroys the Score instance.
 */
Score::~Score() = default;

/**
 * @brief Updates the current score by adding the specified points.
 * 
 * @param points The number of points to add to the current score.
 */
void Score::update(int points) {
    score_ += points;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score value.
 */
int Score::get_score() const {
    return score_;
}