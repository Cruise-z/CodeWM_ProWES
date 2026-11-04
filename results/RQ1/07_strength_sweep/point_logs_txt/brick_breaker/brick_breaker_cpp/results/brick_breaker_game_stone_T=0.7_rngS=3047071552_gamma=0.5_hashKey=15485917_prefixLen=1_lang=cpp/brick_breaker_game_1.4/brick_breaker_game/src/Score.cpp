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
    : points_(0) {
  // Constructor initializes score to zero points
}

std::string Score::update(int points) {
  // Add the specified points to the current score
  points_ += points;
  
  // Return success status
  return "Score updated successfully";
}

int Score::getPoints() const {
  // Return the current score
  return points_;
}