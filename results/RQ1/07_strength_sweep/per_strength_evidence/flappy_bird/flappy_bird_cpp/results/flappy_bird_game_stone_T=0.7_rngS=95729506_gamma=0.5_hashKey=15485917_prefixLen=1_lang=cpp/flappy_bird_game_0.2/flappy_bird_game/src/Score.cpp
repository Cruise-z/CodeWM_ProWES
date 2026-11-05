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

// Constructor initializes the score to zero
Score::Score() : score_(0) {}

// Update the score (e.g., when the bird passes through a pipe)
void Score::update() {
  // In a simple implementation, we just increment the score
  // In a more complex game, this might be triggered by passing through pipes
  ++score_;
}

// Get the current score
int Score::get_score() const {
  return score_;
}