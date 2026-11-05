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
 * This class encapsulates the behavior of pipes, including their movement
 * and generation. Pipes consist of an upper and lower pipe segment that
 * create a gap for the bird to fly through.
 */
class Pipe {
 public:
  /**
   * @brief Construct a new Pipe object.
   * 
   * Initializes the pipe with default position and size values.
   */
  Pipe();

  /**
   * @brief Move the pipe horizontally.
   * 
   * This method updates the pipe's horizontal position to simulate
   * movement across the screen.
   */
  void move();

  /**
   * @brief Generate a new pipe at the right edge of the screen.
   * 
   * This method creates a new pipe with random height for the gap
   * and positions it at the far right of the game area.
   */
  void generate();

 private:
  float x_;         ///< Horizontal position of the pipe
  float y_top_;     ///< Vertical position of the top pipe
  float y_bottom_;  ///< Vertical position of the bottom pipe
  float width_;     ///< Width of the pipe
  float gap_;       ///< Height of the gap between pipes
};

#endif  // INCLUDE_PIPE_H_