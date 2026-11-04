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
 * @brief Construct a new Score object.
 * 
 * Initializes the score to zero.
 */
Score::Score() : score(0) {}

/**
 * @brief Destroy the Score object.
 */
Score::~Score() = default;

/**
 * @brief Update the score based on game events.
 * 
 * This method should be called when the player earns points,
 * such as when passing through pipes.
 */
void Score::update() {
    ++score;
}

/**
 * @brief Get the current score.
 * 
 * @return int The player's current score.
 */
int Score::getScore() const {
    return score;
}

/**
 * @brief Reset the score to zero.
 * 
 * This method clears the current score and resets it to the starting value.
 */
void Score::reset() {
    score = 0;
}