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

#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe() : x_position_(800.0f), y_position_(0.0f) {
  // Seed the random number generator
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
  generate();
}

void Pipe::move() {
  x_position_ -= kSpeed;
}

void Pipe::generate() {
  // Generate a random y position for the gap
  // Ensure the gap stays within the screen bounds
  const int min_gap_y = 50;
  const int max_gap_y = 550;
  y_position_ = static_cast<float>(min_gap_y + std::rand() % (max_gap_y - min_gap_y));
}

float Pipe::GetX() const {
  return x_position_;
}

float Pipe::GetY() const {
  return y_position_;
}