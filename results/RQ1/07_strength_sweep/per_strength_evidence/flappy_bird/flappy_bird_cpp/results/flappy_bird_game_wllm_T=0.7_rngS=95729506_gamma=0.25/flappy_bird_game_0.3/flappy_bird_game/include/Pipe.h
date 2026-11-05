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
 * @brief Pipe entity in the Flappy Bird game
 * 
 * This class represents the pipe obstacles in the game, handling their
 * generation and movement across the screen.
 */
class Pipe {
 public:
  /**
   * @brief Construct a new Pipe object
   */
  Pipe();

  /**
   * @brief Move the pipe horizontally
   * 
   * This method updates the pipe's position, moving it leftward to simulate
   * the bird flying through the level.
   */
  void move();

  /**
   * @brief Generate a new pipe at the right edge of the screen
   * 
   * This method creates a new pipe pair (top and bottom) at the right edge
   * of the game area, ready to start moving leftward.
   */
  void generate();

 private:
  float x_;         ///< Current horizontal position of the pipe
  float y_top_;     ///< Vertical position of the top pipe
  float y_bottom_;  ///< Vertical position of the bottom pipe
  float width_;     ///< Width of the pipe
  float gap_;       ///< Vertical gap between top and bottom pipes
};

#endif  // INCLUDE_PIPE_H_