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
 * @brief Represents a pipe obstacle in the flappy bird game
 * 
 * This class handles the pipe's position, movement, and generation logic
 */
class Pipe {
 public:
  /**
   * @brief Construct a new Pipe object
   * 
   * Initializes the pipe with default starting position and size
   */
  Pipe();

  /**
   * @brief Move the pipe horizontally
   * 
   * This simulates the pipe moving from right to left across the screen
   */
  void move();

  /**
   * @brief Generate a new pipe at a random height
   * 
   * Creates a new pipe with a randomized vertical position
   */
  void generate();

  /**
   * @brief Get the current X position of the pipe
   * 
   * @return float The pipe's X coordinate
   */
  float getX() const;

  /**
   * @brief Get the current Y position of the top pipe
   * 
   * @return float The top pipe's Y coordinate
   */
  float getTopY() const;

  /**
   * @brief Get the current Y position of the bottom pipe
   * 
   * @return float The bottom pipe's Y coordinate
   */
  float getBottomY() const;

  /**
   * @brief Get the width of the pipe
   * 
   * @return float The pipe's width
   */
  float getWidth() const;

  /**
   * @brief Check if the pipe has moved off-screen
   * 
   * @return true if the pipe is no longer visible
   * @return false if the pipe is still visible
   */
  bool isOffScreen() const;

 private:
  static constexpr float kInitialXPosition = 400.0f;  ///< Default starting X position
  static constexpr float kPipeWidth = 60.0f;         ///< Width of the pipe
  static constexpr float kPipeSpeed = 3.0f;          ///< Speed at which pipes move
  static constexpr float kGapHeight = 150.0f;        ///< Vertical gap between pipes
  static constexpr float kMinPipeHeight = 50.0f;     ///< Minimum pipe height
  static constexpr float kMaxPipeHeight = 350.0f;    ///< Maximum pipe height

  float x_position_;     ///< Current X position of the pipe
  float top_y_;          ///< Y position of the top pipe
  float bottom_y_;       ///< Y position of the bottom pipe
  bool off_screen_;      ///< Flag indicating if pipe is off-screen
};

#endif  // INCLUDE_PIPE_H_