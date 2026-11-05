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

Pipe::Pipe() : x_position_(kScreenRight_), y_position_(0.0f) {}

void Pipe::move() {
  x_position_ -= kSpeed_;
}

void Pipe::generate(float x_position) {
  x_position_ = x_position;
  // Randomly generate a y position for the gap
  // For simplicity, we'll just set it to a fixed value
  // In a real implementation, this would be randomized
  y_position_ = 100.0f;  // Example fixed position
}

float Pipe::get_x_position() const {
  return x_position_;
}

float Pipe::get_y_position() const {
  return y_position_;
}

bool Pipe::is_off_screen() const {
  return x_position_ + kWidth_ < kScreenLeft_;
}