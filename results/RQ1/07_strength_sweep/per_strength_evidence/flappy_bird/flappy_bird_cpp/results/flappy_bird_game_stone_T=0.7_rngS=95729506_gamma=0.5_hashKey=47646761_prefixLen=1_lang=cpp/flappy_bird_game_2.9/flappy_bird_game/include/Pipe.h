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
 * This class handles the pipe's position, movement, and generation logic.
 */
class Pipe {
 public:
  /**
   * @brief Default constructor
   * 
   * Initializes the pipe with default position and size values.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally to the left
   * 
   * This method updates the pipe's position to simulate movement
   * across the screen.
   */
  void move();

  /**
   * @brief Generates a new pipe at the right edge of the screen
   * 
   * This method resets the pipe's position to start from the right edge
   * and generates a random gap position.
   */
  void generate();

  /**
   * @brief Gets the current X position of the pipe
   * 
   * @return float The X coordinate of the pipe's position
   */
  float GetX() const;

  /**
   * @brief Gets the gap position of the pipe
   * 
   * @return float The Y coordinate where the gap starts
   */
  float GetGapPosition() const;

 private:
  static constexpr float kDefaultXPosition = 400.0f;  ///< Default X position
  static constexpr float kPipeSpeed = 3.0f;          ///< Speed of pipe movement
  static constexpr float kPipeWidth = 50.0f;         ///< Width of the pipe
  static constexpr float kGapSize = 150.0f;          ///< Size of the gap between pipes
  static constexpr float kGapMinPosition = 50.0f;    ///< Minimum Y position for gap
  static constexpr float kGapMaxPosition = 400.0f;   ///< Maximum Y position for gap

  float x_position_;     ///< Current X position of the pipe
  float gap_position_;   ///< Y position of the gap in the pipe
};

#endif  // INCLUDE_PIPE_H_