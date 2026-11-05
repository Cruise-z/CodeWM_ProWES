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

Pipe::Pipe() : x_position_(800.0), top_height_(0.0), bottom_height_(0.0) {}

void Pipe::move() {
  // Move the pipe horizontally to the left
  x_position_ -= kSpeed;
}

void Pipe::generate() {
  // Generate a new pipe at a random height
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_real_distribution<> dis(100.0, 400.0);
  
  // Random height for the top pipe
  top_height_ = dis(gen);
  
  // Bottom pipe starts right below the top pipe with a gap
  bottom_height_ = top_height_ + kGap;
}