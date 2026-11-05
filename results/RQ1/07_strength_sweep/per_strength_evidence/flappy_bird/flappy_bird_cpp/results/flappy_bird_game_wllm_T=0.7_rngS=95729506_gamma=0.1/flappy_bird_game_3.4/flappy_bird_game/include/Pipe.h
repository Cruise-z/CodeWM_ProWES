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
 * This class encapsulates the pipe's movement and generation logic.
 */
class Pipe {
 public:
  /**
   * @brief Constructs a new Pipe object.
   */
  Pipe();
  
  /**
   * @brief Moves the pipe horizontally towards the bird.
   * 
   * This updates the pipe's position in each game tick.
   */
  void move();
  
  /**
   * @brief Generates a new pipe at the right edge of the screen.
   * 
   * This creates a new pipe pair with random height for the next obstacle.
   */
  void generate();
  
 private:
  float x_;         ///< The horizontal position of the pipe
  float y_top_;     ///< The vertical position of the top pipe
  float y_bottom_;  ///< The vertical position of the bottom pipe
  float width_;     ///< The width of the pipe
  float gap_;       ///< The gap between top and bottom pipes
  bool passed_;     ///< Whether the bird has passed through this pipe
};

#endif  // INCLUDE_PIPE_H_