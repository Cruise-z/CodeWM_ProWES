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
 * @brief Constructs a new Score instance with default values
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {}

/**
 * @brief Updates the score based on game events
 * 
 * This method increases the score when a tank is destroyed or other
 * scoring events occur. The amount added to the score depends on
 * the type of event.
 */
void Score::update() {
    // For this basic implementation, we'll increment the score by 100 points
    // and increase the tank count by 1 for each update
    score_ += 100;
    tanks_destroyed_++;
}

/**
 * @brief Gets the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed
 * 
 * @return int The count of destroyed tanks
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}