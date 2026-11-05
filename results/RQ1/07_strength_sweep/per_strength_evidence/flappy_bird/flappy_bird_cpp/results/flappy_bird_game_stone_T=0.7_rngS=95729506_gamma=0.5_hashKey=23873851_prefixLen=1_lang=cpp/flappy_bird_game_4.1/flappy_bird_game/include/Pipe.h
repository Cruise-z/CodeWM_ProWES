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
 * This class handles the pipe's generation and movement mechanics
 * to create the obstacle course for the player's bird.
 */
class Pipe {
 public:
  /**
   * @brief Construct a new Pipe object
   */
  Pipe();

  /**
   * @brief Move the pipe horizontally towards the bird
   * 
   * This simulates the pipe moving leftward to create the illusion
   * of forward motion in the game world.
   */
  void move();

  /**
   * @brief Generate a new pipe at a random vertical position
   * 
   * Creates a new pipe pair (top and bottom) at a randomized height
   * to provide challenge for the player.
   */
  void generate();

 private:
  float x_position_;     ///< Horizontal position of the pipe
  float y_top_;          ///< Vertical position of the top pipe
  float y_bottom_;       ///< Vertical position of the bottom pipe
  float pipe_width_;     ///< Width of the pipe
  float pipe_gap_;       ///< Gap between top and bottom pipes
  bool is_active_;       ///< Flag indicating if the pipe is currently active in the game
};

#endif  // INCLUDE_PIPE_H_