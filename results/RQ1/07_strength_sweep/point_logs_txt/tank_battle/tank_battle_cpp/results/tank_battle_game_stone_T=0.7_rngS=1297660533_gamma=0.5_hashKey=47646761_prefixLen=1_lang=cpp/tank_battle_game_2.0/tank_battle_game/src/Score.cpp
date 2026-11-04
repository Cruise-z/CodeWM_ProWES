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

Score::Score()
    : score_(0),
      tanks_destroyed_(0) {}

Score::~Score() = default;

void Score::update() {
    ++tanks_destroyed_;
    score_ += 100;  // Example scoring: 100 points per tank destroyed
}

int Score::get_score() const {
    return score_;
}

int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}