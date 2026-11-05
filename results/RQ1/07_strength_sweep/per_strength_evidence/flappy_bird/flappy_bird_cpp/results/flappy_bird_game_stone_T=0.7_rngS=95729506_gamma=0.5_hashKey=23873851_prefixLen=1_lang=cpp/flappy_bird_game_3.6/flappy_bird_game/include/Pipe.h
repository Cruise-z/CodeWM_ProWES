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
 * @brief Represents a pipe obstacle in the Flappy Bird game
 * 
 * This class handles the pipe's generation and movement behavior
 * to create obstacles for the player to navigate through.
 */
class Pipe {
 public:
  /**
   * @brief Construct a new Pipe object
   */
  Pipe();

  /**
   * @brief Move the pipe horizontally towards the left
   * 
   * This simulates the pipe moving across the screen
   */
  void move();

  /**
   * @brief Generate a new pipe at a random position
   * 
   * Creates a new pipe with randomized gap position for the next obstacle
   */
  void generate();

 private:
  bool is_moving_;    ///< Flag indicating if the pipe is currently moving
  bool is_generated_; ///< Flag indicating if the pipe has been generated
};

#endif  // INCLUDE_PIPE_H_