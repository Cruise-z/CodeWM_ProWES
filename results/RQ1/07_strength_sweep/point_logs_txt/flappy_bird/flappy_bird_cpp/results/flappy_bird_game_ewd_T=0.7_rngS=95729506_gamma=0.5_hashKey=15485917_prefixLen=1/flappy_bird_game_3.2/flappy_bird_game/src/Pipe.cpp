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

Pipe::Pipe()
    : x_position_(800.0f),
      top_pipe_y_position_(0.0f),
      bottom_pipe_y_position_(0.0f),
      width_(50.0f),
      has_passed_bird_(false) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  generate();
}

void Pipe::move() {
  // Move pipe leftward
  x_position_ -= 2.0f;  // Adjust speed as needed
}

void Pipe::generate() {
  // Generate a random height for the gap (between 150 and 400 pixels from top)
  const int gap_height = 150 + std::rand() % 250;
  const int gap_y_position = 150 + std::rand() % 300;  // Position of the gap

  // Calculate top pipe height and bottom pipe height
  top_pipe_y_position_ = gap_y_position;
  bottom_pipe_y_position_ = gap_y_position + gap_height;

  // Reset the flag when generating a new pipe
  has_passed_bird_ = false;
}

float Pipe::get_x_position() const {
  return x_position_;
}

float Pipe::get_top_pipe_y_position() const {
  return top_pipe_y_position_;
}

float Pipe::get_bottom_pipe_y_position() const {
  return bottom_pipe_y_position_;
}

float Pipe::get_width() const {
  return width_;
}

bool Pipe::has_passed_bird() const {
  return has_passed_bird_;
}

void Pipe::reset() {
  x_position_ = 800.0f;  // Reset to right edge of screen
  has_passed_bird_ = false;
}