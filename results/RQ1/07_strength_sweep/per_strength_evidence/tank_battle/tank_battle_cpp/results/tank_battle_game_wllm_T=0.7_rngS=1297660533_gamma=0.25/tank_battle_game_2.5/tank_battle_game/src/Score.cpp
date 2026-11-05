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

// Constructor implementation - initializes score and tanks destroyed count to zero
Score::Score() : score_(0), tanks_destroyed_(0) {}

// Update method implementation - increases the score and tanks destroyed count
void Score::update() {
    score_ += 100;  // Increase score by 100 points
    tanks_destroyed_ += 1;  // Increment tanks destroyed counter
}

// Get score method implementation - returns the current score value
int Score::get_score() const {
    return score_;
}

// Get tanks destroyed method implementation - returns the count of destroyed tanks
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}