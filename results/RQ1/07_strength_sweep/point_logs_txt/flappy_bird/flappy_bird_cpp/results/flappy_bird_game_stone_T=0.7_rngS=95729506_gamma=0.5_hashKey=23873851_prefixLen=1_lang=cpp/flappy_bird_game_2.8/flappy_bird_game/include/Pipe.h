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
 * @brief Represents a pipe entity in the Flappy Bird game.
 * 
 * The Pipe class handles the generation and movement of pipes,
 * which the bird must navigate through.
 */
class Pipe {
 public:
  /**
   * @brief Initializes a new Pipe instance.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally towards the left.
   * 
   * This method updates the pipe's position, typically called each frame
   * to simulate the pipe moving towards the bird.
   */
  void move();

  /**
   * @brief Generates a new pipe at a random vertical position.
   * 
   * This method creates a new pipe with appropriate gaps for the bird to pass through.
   * The pipe is positioned at the right edge of the screen.
   */
  void generate();

 private:
  // Private members can be added here if needed for implementation
  // For now, keeping it minimal as per the interface design
};

#endif  // INCLUDE_PIPE_H_