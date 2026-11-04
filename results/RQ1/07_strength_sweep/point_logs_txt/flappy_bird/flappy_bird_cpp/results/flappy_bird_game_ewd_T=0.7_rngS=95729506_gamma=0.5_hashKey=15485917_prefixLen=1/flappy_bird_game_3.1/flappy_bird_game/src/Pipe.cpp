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
    : x_position_(kScreenRightEdge),
      top_pipe_y_position_(0.0f),
      top_pipe_height_(0.0f),
      bottom_pipe_y_position_(0.0f),
      bottom_pipe_height_(0.0f),
      is_active_(false) {
  // Seed the random number generator
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

void Pipe::move() {
  x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
  // Generate a random height for the top pipe (between 50 and 300)
  top_pipe_height_ = static_cast<float>(50 + std::rand() % 251);
  
  // Calculate bottom pipe properties based on top pipe height and gap
  top_pipe_y_position_ = 0.0f;
  bottom_pipe_y_position_ = top_pipe_height_ + kPipeGap;
  bottom_pipe_height_ = kScreenRightEdge - top_pipe_height_ - kPipeGap;
  
  // Reset x position to the right edge
  x_position_ = kScreenRightEdge;
  
  // Mark as active
  is_active_ = true;
}

float Pipe::get_x_position() const {
  return x_position_;
}

float Pipe::get_top_pipe_y_position() const {
  return top_pipe_y_position_;
}

float Pipe::get_top_pipe_height() const {
  return top_pipe_height_;
}

float Pipe::get_bottom_pipe_y_position() const {
  return bottom_pipe_y_position_;
}

float Pipe::get_bottom_pipe_height() const {
  return bottom_pipe_height_;
}

bool Pipe::is_off_screen() const {
  return x_position_ < kScreenLeftEdge;
}