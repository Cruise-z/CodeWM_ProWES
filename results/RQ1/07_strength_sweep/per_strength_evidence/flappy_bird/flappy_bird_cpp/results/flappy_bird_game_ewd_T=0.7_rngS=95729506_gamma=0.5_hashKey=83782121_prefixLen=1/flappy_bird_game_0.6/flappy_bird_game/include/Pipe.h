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

  // Move the pipe horizontally
  void move();

  // Generate a new pipe at a random height
  void generate();

 private:
  // Horizontal position of the pipe
  double x_;

  // Vertical position of the top pipe
  double top_height_;

  // Vertical position of the bottom pipe
  double bottom_height_;

  // Width of the pipe
  double width_;

  // Speed at which the pipe moves
  double speed_;
};

#endif  // INCLUDE_PIPE_H_