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
 * @brief Represents a pipe entity in the Flappy Bird game.
 * 
 * The Pipe class handles the pipe's position, movement, and generation logic.
 */
class Pipe {
 public:
  /**
   * @brief Initializes a new Pipe instance.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally to simulate scrolling.
   * 
   * This method updates the pipe's x position to create the illusion of movement.
   */
  void move();

  /**
   * @brief Generates a new pipe at a random height.
   * 
   * This method creates a new pipe with a randomized gap position.
   */
  void generate();

 private:
  float x_position_;     ///< Current horizontal position of the pipe
  float gap_position_;   ///< Vertical position of the gap in the pipe
  static constexpr float kPipeSpeed_ = 3.0f;     ///< Speed at which pipes move left
  static constexpr float kPipeWidth_ = 80.0f;    ///< Width of the pipe
  static constexpr float kGapHeight_ = 200.0f;   ///< Height of the gap between pipes
};

#endif  // INCLUDE_PIPE_H_