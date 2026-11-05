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
 * 
 * This class encapsulates the pipe's movement logic and generation behavior.
 */
class Pipe {
 public:
  /**
   * @brief Initializes a new Pipe instance.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally.
   * 
   * This method updates the pipe's position to simulate movement
   * from right to left across the screen.
   */
  void move();

  /**
   * @brief Generates a new pipe at the right edge of the screen.
   * 
   * This method creates a new pipe with random height values
   * for the top and bottom sections.
   */
  void generate();

 private:
  // Pipe's horizontal position
  float x_;
  
  // Pipe's vertical position for top section
  float top_height_;
  
  // Pipe's vertical position for bottom section
  float bottom_height_;
  
  // Flag indicating whether the pipe has been passed by the bird
  bool passed_;
};

#endif  // INCLUDE_PIPE_H_