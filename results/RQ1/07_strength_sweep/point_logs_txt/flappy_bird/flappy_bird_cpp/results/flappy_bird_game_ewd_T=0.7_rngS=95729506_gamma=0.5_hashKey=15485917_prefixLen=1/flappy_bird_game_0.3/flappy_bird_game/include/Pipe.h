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

/**
 * @brief Represents a pipe obstacle in the Flappy Bird game.
 */
class Pipe {
 public:
  /**
   * @brief Constructs a new Pipe object.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally to simulate scrolling.
   */
  void move();

  /**
   * @brief Generates a new pipe at the right edge of the screen.
   */
  void generate();

 private:
  // Internal state variables for the pipe's position and dimensions
  double x_;
  double y_top_;
  double y_bottom_;
  double width_;
  double gap_;
};

#endif  // INCLUDE_PIPE_H_