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
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero and sets the destroyed tanks count to zero.
 */
Score::Score()
    : score_(0),
      destroyed_tanks_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score when a tank is destroyed
 * 
 * This method increments the score by a fixed amount and increases
 * the count of destroyed tanks.
 */
void Score::update() {
    score_ += 100;  // Fixed points for destroying a tank
    destroyed_tanks_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The number of tanks destroyed
 */
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}