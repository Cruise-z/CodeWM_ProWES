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
 * This class handles the pipe's movement and generation logic,
 * including positioning and collision detection.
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
   * This method updates the pipe's position to simulate movement
   * across the screen.
   */
  void move();

  /**
   * @brief Generate a new pipe at a random height
   * 
   * This method creates a new pipe with randomized vertical position
   * to provide challenge for the player.
   */
  void generate();

  /**
   * @brief Get the current X position of the pipe
   * 
   * @return float The X coordinate of the pipe's position
   */
  float get_x_position() const;

  /**
   * @brief Get the top pipe's Y position
   * 
   * @return float The Y coordinate of the top pipe's position
   */
  float get_top_pipe_y() const;

  /**
   * @brief Get the bottom pipe's Y position
   * 
   * @return float The Y coordinate of the bottom pipe's position
   */
  float get_bottom_pipe_y() const;

  /**
   * @brief Check if the pipe has moved off-screen
   * 
   * @return true If the pipe is no longer visible on screen
   * @return false If the pipe is still visible on screen
   */
  bool is_off_screen() const;

 private:
  float x_position_;     ///< Current X coordinate of the pipe
  float top_pipe_y_;     ///< Y coordinate of the top pipe
  float bottom_pipe_y_;  ///< Y coordinate of the bottom pipe
  static constexpr float kPipeSpeed = 2.0f;  ///< Speed at which pipes move
  static constexpr float kPipeWidth = 80.0f;///< Width of the pipe
  static constexpr float kPipeGap = 200.0f; ///< Vertical gap between pipes
};

#endif  // INCLUDE_PIPE_H_