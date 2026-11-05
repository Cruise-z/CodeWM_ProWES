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
    : x_position_(800.0),
      top_pipe_y_(0.0),
      top_pipe_height_(0.0),
      bottom_pipe_height_(0.0),
      is_off_screen_(false) {
  // Seed random number generator
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

void Pipe::move() {
  x_position_ -= kPipeSpeed;
  
  // Check if pipe is off screen
  if (x_position_ < -kPipeWidth) {
    is_off_screen_ = true;
  }
}

void Pipe::generate(double x_position) {
  x_position_ = x_position;
  is_off_screen_ = false;
  
  // Generate random heights for the pipes
  // Top pipe height between 50 and 350
  top_pipe_height_ = 50.0 + std::rand() % 301;
  // Bottom pipe starts after the top pipe and gap
  bottom_pipe_height_ = 600.0 - top_pipe_height_ - kPipeGap;
  // Set the y position of the top pipe
  top_pipe_y_ = 0.0;
}

double Pipe::get_x_position() const {
  return x_position_;
}

double Pipe::get_top_pipe_y() const {
  return top_pipe_y_;
}

double Pipe::get_top_pipe_height() const {
  return top_pipe_height_;
}

double Pipe::get_bottom_pipe_height() const {
  return bottom_pipe_height_;
}

bool Pipe::is_off_screen() const {
  return is_off_screen_;
}