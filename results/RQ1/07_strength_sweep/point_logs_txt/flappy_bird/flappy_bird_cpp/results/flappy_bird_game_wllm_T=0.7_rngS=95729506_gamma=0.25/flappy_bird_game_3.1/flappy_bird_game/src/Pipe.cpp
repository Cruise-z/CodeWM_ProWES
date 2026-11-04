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
    : x_position_(800.0f),
      top_pipe_y_(0.0f),
      bottom_pipe_y_(0.0f),
      width_(50.0f),
      gap_(150.0f),
      speed_(3.0f) {}

void Pipe::move() {
  // Move the pipe to the left at the specified speed
  x_position_ -= speed_;
}

void Pipe::generate() {
  // Reset the pipe to the right edge of the screen
  x_position_ = 800.0f;
  
  // Generate random height for the gap (between 100 and 400 pixels from the top)
  // This creates a different gap height each time
  float gap_top = 100.0f + static_cast<float>(rand() % 300);
  
  // Set the positions of the top and bottom pipes
  top_pipe_y_ = gap_top;
  bottom_pipe_y_ = gap_top + gap_;
}