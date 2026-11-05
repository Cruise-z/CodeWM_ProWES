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
 * This method increments the score and the destroyed tanks counter.
 */
void Score::update() {
    score_ += 100;  // Award 100 points for destroying a tank
    destroyed_tanks_ += 1;
}

/**
 * @brief Get the current score
 * 
 * @return Current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return Number of destroyed tanks
 */
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}