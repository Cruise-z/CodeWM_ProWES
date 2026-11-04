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
 * This class handles the pipe's physical properties and behaviors
 * such as movement and generation.
 */
class Pipe {
 public:
  /**
   * @brief Constructs a new Pipe object.
   * 
   * Initializes the pipe with default properties including position and size.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally to simulate scrolling.
   * 
   * This method updates the pipe's x-position to create the illusion of
   * the bird moving forward through the pipes.
   */
  void move();

  /**
   * @brief Generates a new pipe at a random height.
   * 
   * This method creates a new pipe with randomized vertical positioning
   * to provide varying challenge for the player.
   */
  void generate();

  /**
   * @brief Gets the current x-position of the pipe.
   * 
   * @return float The x-coordinate of the pipe's position.
   */
  float get_x_position() const;

 private:
  float x_position_;  ///< Current horizontal position of the pipe
  float y_position_;  ///< Current vertical position of the pipe
  static constexpr float kPipeWidth_ = 50.0f;   ///< Width of the pipe
  static constexpr float kPipeGap_ = 150.0f;    ///< Vertical gap between top and bottom pipes
};

#endif  // INCLUDE_PIPE_H_