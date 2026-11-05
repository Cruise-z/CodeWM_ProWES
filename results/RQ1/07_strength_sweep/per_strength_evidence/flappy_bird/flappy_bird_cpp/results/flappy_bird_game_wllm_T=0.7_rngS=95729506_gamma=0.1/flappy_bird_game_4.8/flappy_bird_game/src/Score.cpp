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
  // In a more complex implementation, this might check for pipe passing events
  // For now, we'll leave it as a placeholder
  // A real implementation might increment score when bird passes through a pipe
}

int Score::get_score() const {
  return score_;
}