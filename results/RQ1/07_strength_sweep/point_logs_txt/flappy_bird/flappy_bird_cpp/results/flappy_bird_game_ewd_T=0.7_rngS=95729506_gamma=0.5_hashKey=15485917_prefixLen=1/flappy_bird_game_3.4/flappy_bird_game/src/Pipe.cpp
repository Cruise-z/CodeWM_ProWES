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

Pipe::Pipe() : x_position_(800.0f), top_pipe_y_(0.0f), bottom_pipe_y_(0.0f) {
  // Seed the random number generator
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

void Pipe::move() {
  // Move the pipe leftward at a constant speed
  x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
  // Generate a new pipe at a random height
  // The top pipe's height is randomly chosen between 50 and 400
  int top_height = std::rand() % 350 + 50;
  
  // Calculate the bottom pipe's height to maintain the gap
  top_pipe_y_ = static_cast<float>(top_height);
  bottom_pipe_y_ = top_pipe_y_ + kPipeGap;
  
  // Reset x position to the right edge of the screen
  x_position_ = 800.0f;
}

float Pipe::get_x_position() const {
  return x_position_;
}

float Pipe::get_top_pipe_y() const {
  return top_pipe_y_;
}

float Pipe::get_bottom_pipe_y() const {
  return bottom_pipe_y_;
}

bool Pipe::is_off_screen() const {
  // Check if the pipe has moved off the left side of the screen
  return x_position_ < -kPipeWidth;
}