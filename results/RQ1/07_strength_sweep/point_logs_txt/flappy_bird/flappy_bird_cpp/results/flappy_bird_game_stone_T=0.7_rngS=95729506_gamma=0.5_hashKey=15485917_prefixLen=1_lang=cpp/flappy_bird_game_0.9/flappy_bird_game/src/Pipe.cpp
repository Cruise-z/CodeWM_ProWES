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

Pipe::Pipe() : x_(800.0), top_height_(0.0), bottom_height_(0.0) {
  // Initialize random seed
  static bool initialized = false;
  if (!initialized) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    initialized = true;
  }
  // Generate initial pipe
  generate();
}

void Pipe::move() {
  // Move pipe left at constant speed
  x_ -= kSpeed;
}

void Pipe::generate() {
  // Generate random height for the gap
  const int kMinHeight = 50;
  const int kMaxHeight = 400;
  const int kWindowHeight = 600;
  
  // Randomly place the gap
  int gap_position = std::rand() % (kWindowHeight - kGap - kMinHeight - kMinHeight) + kMinHeight;
  
  // Set pipe heights
  top_height_ = gap_position;
  bottom_height_ = kWindowHeight - kGap - gap_position;
}