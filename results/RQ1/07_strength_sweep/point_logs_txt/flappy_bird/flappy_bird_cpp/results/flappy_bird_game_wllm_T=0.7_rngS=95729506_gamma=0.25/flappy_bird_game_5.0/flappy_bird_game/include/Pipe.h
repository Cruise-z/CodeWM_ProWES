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
 * This class encapsulates the pipe's movement logic and generation functionality.
 */
class Pipe {
 public:
  /**
   * @brief Constructor for Pipe class.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally.
   * 
   * This method updates the pipe's position, typically moving it leftward
   * to simulate the bird flying through the level.
   */
  void move();

  /**
   * @brief Generates a new pipe at a random height.
   * 
   * This method creates a new pipe obstacle at the right edge of the screen
   * at a random vertical position.
   */
  void generate();

 private:
  // Add private members if needed for internal state management
  // For now, keeping it simple as per the interface design
};

#endif  // INCLUDE_PIPE_H_