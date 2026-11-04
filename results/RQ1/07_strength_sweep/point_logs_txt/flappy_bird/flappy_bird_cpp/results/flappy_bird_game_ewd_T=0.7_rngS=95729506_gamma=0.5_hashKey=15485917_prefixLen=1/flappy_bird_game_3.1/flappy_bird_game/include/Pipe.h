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
 * This class handles the pipe's movement and generation logic.
 */
class Pipe {
 public:
  /**
   * @brief Constructs a new Pipe object
   * 
   * Initializes the pipe with default starting position and size.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally to the left
   * 
   * This method updates the pipe's x position to simulate movement.
   */
  void move();

  /**
   * @brief Generates a new pipe at the right edge of the screen
   * 
   * This method resets the pipe's position to start from the right edge,
   * with random height to create a challenge for the player.
   */
  void generate();

  /**
   * @brief Gets the current X position of the pipe
   * 
   * @return float The pipe's horizontal position
   */
  float get_x_position() const;

  /**
   * @brief Gets the current Y position of the top pipe
   * 
   * @return float The top pipe's vertical position
   */
  float get_top_pipe_y_position() const;

  /**
   * @brief Gets the height of the top pipe
   * 
   * @return float The top pipe's height
   */
  float get_top_pipe_height() const;

  /**
   * @brief Gets the Y position of the bottom pipe
   * 
   * @return float The bottom pipe's vertical position
   */
  float get_bottom_pipe_y_position() const;

  /**
   * @brief Gets the height of the bottom pipe
   * 
   * @return float The bottom pipe's height
   */
  float get_bottom_pipe_height() const;

  /**
   * @brief Checks if the pipe has moved off the left side of the screen
   * 
   * @return bool True if the pipe is off-screen, false otherwise
   */
  bool is_off_screen() const;

 private:
  static constexpr float kPipeWidth = 80.0f;        ///< Width of the pipe
  static constexpr float kPipeGap = 200.0f;        ///< Vertical gap between pipes
  static constexpr float kPipeSpeed = 3.0f;        ///< Horizontal speed of the pipe
  static constexpr float kScreenLeftEdge = 0.0f;   ///< Left edge of the screen
  static constexpr float kScreenRightEdge = 400.0f;///< Right edge of the screen

  float x_position_;           ///< Current horizontal position of the pipe
  float top_pipe_y_position_;  ///< Vertical position of the top pipe
  float top_pipe_height_;      ///< Height of the top pipe
  float bottom_pipe_y_position_;///< Vertical position of the bottom pipe
  float bottom_pipe_height_;   ///< Height of the bottom pipe
  bool is_active_;             ///< Whether the pipe is currently active in the game
};

#endif  // INCLUDE_PIPE_H_