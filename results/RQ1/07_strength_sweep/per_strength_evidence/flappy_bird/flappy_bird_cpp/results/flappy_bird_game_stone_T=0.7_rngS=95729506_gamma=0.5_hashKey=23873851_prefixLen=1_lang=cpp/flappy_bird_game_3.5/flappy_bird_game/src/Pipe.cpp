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

// Constructor initializes pipe properties
Pipe::Pipe() : x_(600.0), top_pipe_y_(0.0), bottom_pipe_y_(0.0) {}

// Move the pipe horizontally towards the left
void Pipe::move() {
  x_ -= kSpeed;
}

// Generate a new pipe at a random height
void Pipe::generate() {
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_real_distribution<double> dis(kMinHeight, kMaxHeight);
  
  double random_height = dis(gen);
  top_pipe_y_ = random_height - kGap;
  bottom_pipe_y_ = random_height;
  x_ = 600.0;  // Reset x position to right edge
}