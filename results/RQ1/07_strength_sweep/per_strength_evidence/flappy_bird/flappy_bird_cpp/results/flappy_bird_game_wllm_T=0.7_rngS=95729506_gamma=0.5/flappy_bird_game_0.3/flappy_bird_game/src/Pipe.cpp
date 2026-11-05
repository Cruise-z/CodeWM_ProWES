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

// Default values for pipe properties
const double kPipeWidth = 50.0;
const double kPipeSpeed = 3.0;
const double kGapSize = 150.0;
const double kPipeXStart = 800.0;

Pipe::Pipe() 
    : x_(kPipeXStart),
      top_y_(0.0),
      bottom_y_(0.0),
      width_(kPipeWidth),
      speed_(kPipeSpeed) {
  // Initialize pipe positions when created
  generate();
}

void Pipe::move() {
  x_ -= speed_;
}

void Pipe::generate() {
  // Randomly generate a gap position
  // Assuming screen height is 600, and we want some margin
  const double kMinTopHeight = 50.0;
  const double kMaxTopHeight = 450.0;
  
  // Generate random top pipe height
  top_y_ = kMinTopHeight + static_cast<double>(rand()) / RAND_MAX * (kMaxTopHeight - kMinTopHeight);
  
  // Calculate bottom pipe y position based on gap size
  bottom_y_ = top_y_ + kGapSize;
}