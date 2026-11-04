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
 * @brief Pipe class represents a pipe obstacle in the Flappy Bird game.
 * 
 * This class handles the pipe's movement and generation logic.
 */
class Pipe {
 public:
  /**
   * @brief Constructs a new Pipe object.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally to simulate scrolling.
   * 
   * This method updates the pipe's position to create the illusion of movement.
   */
  void move();

  /**
   * @brief Generates a new pipe at the right edge of the screen.
   * 
   * This method creates a new pipe pair (top and bottom) at the rightmost
   * position of the game screen.
   */
  void generate();

 private:
  static constexpr float kPipeSpeed = 3.0f;   ///< Speed at which pipes move left
  static constexpr float kPipeGap = 150.0f;   ///< Vertical gap between top and bottom pipes
  static constexpr float kPipeWidth = 80.0f;  ///< Width of the pipe
  float x_position_;                          ///< Current horizontal position of the pipe
  float y_top_;                               ///< Vertical position of the top pipe
  float y_bottom_;                            ///< Vertical position of the bottom pipe
  bool passed_;                               ///< Flag indicating if bird has passed through pipe
};

#endif  // INCLUDE_PIPE_H_