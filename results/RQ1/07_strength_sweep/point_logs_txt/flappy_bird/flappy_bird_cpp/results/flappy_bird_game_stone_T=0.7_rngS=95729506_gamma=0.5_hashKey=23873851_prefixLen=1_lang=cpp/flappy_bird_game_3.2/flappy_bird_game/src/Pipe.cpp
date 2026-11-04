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

// Default constructor
Pipe::Pipe()
    : position_x_(800.0),  // Start off-screen to the right
      position_y_(0.0),
      is_active_(false) {
}

// Move the pipe horizontally
void Pipe::move() {
  if (is_active_) {
    position_x_ -= kSpeed;
  }
}

// Generate a new pipe at a given position
void Pipe::generate(double position_x) {
  position_x_ = position_x;
  position_y_ = 100.0 + (rand() % 200);  // Random height between 100 and 300
  is_active_ = true;
}

// Get the current position of the pipe
std::pair<double, double> Pipe::get_position() const {
  return std::make_pair(position_x_, position_y_);
}

// Check if the pipe has moved off-screen
bool Pipe::is_off_screen() const {
  return position_x_ + kWidth < 0;
}

// Check if the bird has passed the pipe
bool Pipe::has_bird_passed(double bird_x) const {
  return bird_x > position_x_ + kWidth && is_active_;
}