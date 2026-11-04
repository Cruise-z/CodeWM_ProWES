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
 * This class encapsulates the pipe's behavior, including movement and generation.
 */
class Pipe {
 public:
  /**
   * @brief Constructs a new Pipe object.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally.
   * 
   * This method updates the pipe's position to simulate movement
   * across the screen.
   */
  void move();

  /**
   * @brief Generates a new pipe at a random height.
   * 
   * This method creates a new pipe with a random vertical position,
   * ensuring proper spacing for gameplay.
   */
  void generate();

 private:
  // The pipe's horizontal position
  float x_position_;
  
  // The pipe's vertical position (top pipe)
  float top_y_position_;
  
  // The pipe's vertical position (bottom pipe)
  float bottom_y_position_;
  
  // The width of the pipe
  float width_;
  
  // The gap between the top and bottom pipes
  float gap_;
};

#endif  // INCLUDE_PIPE_H_