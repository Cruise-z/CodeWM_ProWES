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

// Default constructor
Pipe::Pipe() 
    : x_position_(kScreenRight_), 
      top_height_(0.0f), 
      bottom_height_(0.0f) {}

// Move the pipe horizontally
void Pipe::move() {
  x_position_ -= kPipeSpeed_;
}

// Generate a new pipe at a specified position
void Pipe::generate(float x_position, float top_height) {
  x_position_ = x_position;
  top_height_ = top_height;
  bottom_height_ = kScreenHeight_ - top_height_ - kGap_;
}

// Get the current x position of the pipe
float Pipe::get_x_position() const {
  return x_position_;
}

// Get the height of the top pipe
float Pipe::get_top_height() const {
  return top_height_;
}

// Get the height of the bottom pipe
float Pipe::get_bottom_height() const {
  return bottom_height_;
}

// Check if the pipe has moved off the screen
bool Pipe::is_off_screen() const {
  return x_position_ + kPipeWidth_ < kScreenLeft_;
}