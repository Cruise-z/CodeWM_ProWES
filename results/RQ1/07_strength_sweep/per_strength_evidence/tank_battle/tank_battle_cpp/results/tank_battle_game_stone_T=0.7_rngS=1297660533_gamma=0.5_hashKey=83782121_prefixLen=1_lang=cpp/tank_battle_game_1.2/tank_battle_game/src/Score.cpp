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
 * Initializes the score to zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score based on destroyed tanks
 * 
 * Adds points to the score for each tank destroyed. Each tank destroyed
 * awards 100 points.
 * 
 * @param tanks_destroyed Number of tanks destroyed (default is 1)
 */
void Score::update(int tanks_destroyed) {
    score_ += tanks_destroyed * 100;
}

/**
 * @brief Reset the score to zero
 * 
 * Sets the current score back to zero.
 */
void Score::reset() {
    score_ = 0;
}

/**
 * @brief Get the current score
 * 
 * @return int Current score value
 */
int Score::get_score() const {
    return score_;
}