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
 * This class encapsulates the pipe's movement logic and generation behavior.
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
   * This method updates the pipe's position each frame.
   */
  void move();

  /**
   * @brief Generates a new pipe at the specified position.
   * 
   * This method creates a new pipe with appropriate gaps for the bird to pass through.
   */
  void generate();

 private:
  // Internal state for the pipe's position
  float x_;
  float y_;
  float width_;
  float gap_;
};

#endif  // INCLUDE_PIPE_H_