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
 * @brief Pipe class represents the pipe obstacles in the Flappy Bird game.
 * 
 * This class handles the pipe generation and movement logic.
 */
class Pipe {
 public:
  /**
   * @brief Constructor for Pipe.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally.
   * 
   * This method updates the pipe's position, typically moving it leftward
   * to simulate the bird flying through pipes.
   */
  void move();

  /**
   * @brief Generates a new pipe pair.
   * 
   * This method creates a new set of pipes (top and bottom) at a random height
   * for the bird to navigate through.
   */
  void generate();

 private:
  // Add any necessary private members here
  // For example, position, size, etc.
  float x_position_;
  float y_top_position_;
  float y_bottom_position_;
  float width_;
  float gap_;
};

#endif  // INCLUDE_PIPE_H_