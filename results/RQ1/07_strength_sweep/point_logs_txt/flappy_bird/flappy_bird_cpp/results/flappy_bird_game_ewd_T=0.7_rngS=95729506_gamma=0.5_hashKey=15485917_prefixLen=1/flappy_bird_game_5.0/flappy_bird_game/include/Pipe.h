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
  // Default constructor
  Pipe();

  // Move the pipe leftward
  void move();

  // Generate a new pipe at the right edge
  void generate();

  // Get the current x position of the pipe
  float get_x_position() const;

  // Get the current y position of the pipe
  float get_y_position() const;

  // Get the width of the pipe
  float get_width() const;

 private:
  // Current x position of the pipe
  float x_position_;

  // Current y position of the pipe
  float y_position_;

  // Width of the pipe
  float width_;
};

#endif  // INCLUDE_PIPE_H_