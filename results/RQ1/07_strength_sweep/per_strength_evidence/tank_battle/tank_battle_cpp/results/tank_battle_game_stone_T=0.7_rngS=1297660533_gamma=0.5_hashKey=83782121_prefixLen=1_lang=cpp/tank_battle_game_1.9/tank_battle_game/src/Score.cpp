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
Score::Score() : score_(0), tanks_destroyed_(0) {
    // Initialize score and tanks destroyed count
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {
    // Score destructor - no dynamic allocation in this simple implementation
}

/**
 * @brief Update the score
 * 
 * This method updates the score based on game events such as destroying tanks.
 * The exact scoring rules would be implemented here.
 */
void Score::update() {
    // Increment the number of tanks destroyed
    tanks_destroyed_++;
    
    // Simple scoring rule: each tank destroyed gives 10 points
    score_ += 10;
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
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}