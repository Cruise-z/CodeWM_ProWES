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
 * @brief Constructs a new Score instance.
 * 
 * Initializes the score to zero and sets the destroyed tanks count to zero.
 */
Score::Score() : score_(0), destroyed_tanks_(0) {}

/**
 * @brief Updates the score based on game events.
 * 
 * This method should be called when a tank is destroyed to increment the score.
 * The exact scoring rules can be implemented here.
 */
void Score::update() {
    score_ += 100;  // Example scoring: 100 points per tank destroyed
    destroyed_tanks_++;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed.
 * 
 * @return The count of destroyed tanks
 */
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}