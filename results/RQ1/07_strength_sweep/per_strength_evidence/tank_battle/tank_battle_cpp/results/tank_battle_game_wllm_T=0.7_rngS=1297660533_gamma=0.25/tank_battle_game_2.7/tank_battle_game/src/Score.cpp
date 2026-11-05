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
 * @brief Constructs a new Score instance with zero initial score.
 */
Score::Score() : score_(0) {}

/**
 * @brief Updates the score based on the number of tanks destroyed.
 * 
 * @param tanks_destroyed The number of tanks destroyed in the event
 */
void Score::update(int tanks_destroyed) {
    // Assuming each tank destroyed gives 100 points
    score_ += tanks_destroyed * 100;
}

/**
 * @brief Gets the current score.
 * 
 * @return The current score value
 */
int Score::get_score() const {
    return score_;
}