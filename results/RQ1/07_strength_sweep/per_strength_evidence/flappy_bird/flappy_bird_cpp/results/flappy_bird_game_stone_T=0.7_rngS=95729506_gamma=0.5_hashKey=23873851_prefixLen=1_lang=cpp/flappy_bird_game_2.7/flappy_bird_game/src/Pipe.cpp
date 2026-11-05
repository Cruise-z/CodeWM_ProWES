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

Pipe::Pipe()
    : position_x_(800.0),
      top_pipe_height_(0.0),
      bottom_pipe_height_(0.0),
      width_(80.0),
      gap_(200.0),
      speed_(3.0) {
  // Initialize with default values
  generate();
}

void Pipe::move() {
  // Move the pipe leftward at the defined speed
  position_x_ -= speed_;
}

void Pipe::generate() {
  // Reset pipe position to the right edge
  position_x_ = 800.0;
  
  // Generate random height for the top pipe (between 50 and 400)
  // This ensures there's enough space for the bird to pass through
  top_pipe_height_ = 50.0 + static_cast<double>(rand() % 350);
  
  // Calculate bottom pipe height based on gap and top pipe height
  bottom_pipe_height_ = 600.0 - top_pipe_height_ - gap_;
}