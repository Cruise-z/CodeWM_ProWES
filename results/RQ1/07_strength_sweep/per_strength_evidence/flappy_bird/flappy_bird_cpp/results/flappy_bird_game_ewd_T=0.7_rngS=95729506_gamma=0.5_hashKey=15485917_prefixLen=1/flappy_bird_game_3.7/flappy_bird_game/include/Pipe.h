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

#ifndef INCLUDE_PIPE_H_
#define INCLUDE_PIPE_H_

class Pipe {
 public:
  // Constructor initializes pipe at starting position
  Pipe();

  // Move the pipe leftward
  void move();

  // Generate a new pipe at a random height
  void generate();

  // Get the current x-position of the pipe
  float get_x_position() const;

  // Get the current y-position of the pipe
  float get_y_position() const;

  // Get the width of the pipe
  float get_width() const;

  // Get the gap size of the pipe
  float get_gap_size() const;

 private:
  // Current x-position of the pipe
  float x_position_;

  // Current y-position of the pipe
  float y_position_;

  // Width of the pipe
  static constexpr float kWidth = 50.0f;

  // Gap size between top and bottom pipes
  static constexpr float kGapSize = 150.0f;

  // Speed at which the pipe moves leftward
  static constexpr float kSpeed = 2.0f;
};

#endif  // INCLUDE_PIPE_H_