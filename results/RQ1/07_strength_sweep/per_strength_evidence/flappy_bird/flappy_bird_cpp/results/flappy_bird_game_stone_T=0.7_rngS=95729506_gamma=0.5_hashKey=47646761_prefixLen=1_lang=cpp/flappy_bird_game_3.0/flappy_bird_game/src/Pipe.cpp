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
#include <random>

Pipe::Pipe() : x_position_(kDefaultXPosition), gap_position_(0.0f) {
  generate();
}

void Pipe::move() {
  x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
  // Generate a random gap position within the allowed range
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_real_distribution<float> dis(kGapMinPosition, kGapMaxPosition - kGapSize);
  
  gap_position_ = dis(gen);
}

float Pipe::GetX() const {
  return x_position_;
}

float Pipe::GetGapPosition() const {
  return gap_position_;
}