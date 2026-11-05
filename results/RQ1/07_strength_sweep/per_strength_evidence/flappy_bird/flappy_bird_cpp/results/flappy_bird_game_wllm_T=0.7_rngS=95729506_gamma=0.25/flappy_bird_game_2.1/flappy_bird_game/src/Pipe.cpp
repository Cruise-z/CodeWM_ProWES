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

Pipe::Pipe() : x_(800.0), top_height_(0.0), bottom_y_(0.0) {
  // Initialize pipe positions when created
  generate();
}

void Pipe::move() {
  // Move pipe to the left at a constant speed
  x_ -= kSpeed;
}

void Pipe::generate() {
  // Randomly generate pipe heights
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_real_distribution<> dis(100.0, 400.0);
  
  // Generate random top pipe height
  top_height_ = dis(gen);
  
  // Calculate bottom pipe y position based on gap and top height
  bottom_y_ = top_height_ + kGap;
  
  // Reset x position to the right edge of the screen
  x_ = 800.0;
}