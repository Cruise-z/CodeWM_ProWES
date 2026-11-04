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
  // Constructor initializes pipe properties
  Pipe();

  // Move the pipe horizontally towards the left
  void move();

  // Generate a new pipe at the right edge of the screen
  void generate();

 private:
  // Pipe's horizontal position
  double x_;

  // Pipe's vertical position (top pipe)
  double top_height_;

  // Pipe's vertical position (bottom pipe)
  double bottom_y_;

  // Pipe's width
  double width_;

  // Pipe's speed
  double speed_;
};

#endif  // INCLUDE_PIPE_H_