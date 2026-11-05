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
 * @brief Construct a new Score object with default values
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score based on game events
 * 
 * This method increases the score when a tank is destroyed.
 * The amount added to the score depends on the type of tank destroyed.
 */
void Score::update() {
    // For simplicity in this basic implementation, we'll add a fixed amount
    // In a more complete game, this could vary based on tank type or other factors
    score_ += 100;
    tanks_destroyed_++;
}

/**
 * @brief Get the current score
 * 
 * @return int the current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int the number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}