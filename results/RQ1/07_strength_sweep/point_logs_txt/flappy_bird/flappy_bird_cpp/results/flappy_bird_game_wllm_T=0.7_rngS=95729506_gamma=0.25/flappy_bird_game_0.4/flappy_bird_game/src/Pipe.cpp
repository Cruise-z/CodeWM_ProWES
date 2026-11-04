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

Pipe::Pipe() : x_position_(800.0), top_height_(0.0), bottom_height_(0.0) {
  generate();
}

void Pipe::move() {
  x_position_ -= kMoveSpeed;
}

void Pipe::generate() {
  // Randomly generate pipe heights within the specified ranges
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_real_distribution<double> height_dist(kMinPipeHeight, kMaxPipeHeight);
  static std::uniform_real_distribution<double> gap_dist(kMinGap, kMaxGap);
  
  // Generate random top pipe height
  top_height_ = height_dist(gen);
  
  // Calculate bottom pipe height based on the gap and screen constraints
  bottom_height_ = 600.0 - top_height_ - gap_dist(gen);
  
  // Reset x position to the right side of the screen
  x_position_ = 800.0;
}

double Pipe::get_x_position() const {
  return x_position_;
}

double Pipe::get_top_height() const {
  return top_height_;
}

double Pipe::get_bottom_height() const {
  return bottom_height_;
}

bool Pipe::is_off_screen() const {
  return x_position_ + kPipeWidth < 0.0;
}

void Pipe::reset() {
  x_position_ = 800.0;
  top_height_ = 0.0;
  bottom_height_ = 0.0;
}