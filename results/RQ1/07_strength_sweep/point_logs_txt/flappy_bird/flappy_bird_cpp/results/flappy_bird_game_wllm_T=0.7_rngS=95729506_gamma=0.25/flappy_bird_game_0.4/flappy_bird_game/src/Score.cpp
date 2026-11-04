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

Score::Score() : score_(0) {}

void Score::update() {
  // Increment score (this is a simplified implementation)
  // In a real game, this would be triggered when the bird passes through pipes
  score_++;
}

int Score::get_score() const {
  return score_;
}

void Score::reset() {
  score_ = 0;
}