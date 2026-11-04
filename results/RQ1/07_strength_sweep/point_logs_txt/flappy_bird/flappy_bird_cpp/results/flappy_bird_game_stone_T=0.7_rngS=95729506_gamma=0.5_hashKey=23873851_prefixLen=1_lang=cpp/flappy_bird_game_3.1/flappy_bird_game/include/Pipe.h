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
 * The Pipe class handles the pipe's position, movement, and generation logic.
 * Pipes are generated at regular intervals and move horizontally across the screen.
 */
class Pipe {
 public:
  /**
   * @brief Constructs a new Pipe object with default properties.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally to simulate scrolling.
   * 
   * This method updates the pipe's horizontal position, typically called each frame.
   */
  void move();

  /**
   * @brief Generates a new pipe at a random vertical position.
   * 
   * This method creates a new pipe with randomized height and position.
   * It's typically called when a new pipe needs to be added to the game.
   */
  void generate();

 private:
  static constexpr float kPipeSpeed = 3.0f;       ///< Speed at which pipes move left
  static constexpr float kPipeWidth = 80.0f;      ///< Width of the pipe
  static constexpr float kPipeGap = 200.0f;       ///< Vertical gap between top and bottom pipes
  static constexpr float kPipeSpacing = 300.0f;   ///< Horizontal spacing between pipe pairs

  float x_position_;   ///< Current horizontal position of the pipe
  float y_top_;        ///< Vertical position of the top pipe
  float y_bottom_;     ///< Vertical position of the bottom pipe
  bool passed_;        ///< Flag indicating if the bird has passed through this pipe
};

#endif  // INCLUDE_PIPE_H_