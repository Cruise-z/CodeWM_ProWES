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
   * @brief Constructs a new Pipe object
   * 
   * Initializes the pipe at a default position with random height.
   */
  Pipe();

  /**
   * @brief Moves the pipe leftward
   * 
   * Updates the pipe's x-position to simulate movement across the screen.
   */
  void move();

  /**
   * @brief Generates a new pipe at a random height
   * 
   * Creates a new pipe with a randomized gap position for the bird to navigate through.
   */
  void generate();

  /**
   * @brief Gets the current x-position of the pipe
   * 
   * @return float The x-coordinate of the pipe's position
   */
  float get_x_position() const;

  /**
   * @brief Gets the top pipe's bottom y-coordinate
   * 
   * @return float The y-coordinate where the top pipe ends
   */
  float get_top_pipe_bottom() const;

  /**
   * @brief Gets the bottom pipe's top y-coordinate
   * 
   * @return float The y-coordinate where the bottom pipe begins
   */
  float get_bottom_pipe_top() const;

  /**
   * @brief Checks if the pipe has passed the bird's position
   * 
   * @return bool True if the pipe has moved past the bird's x position
   */
  bool has_passed_bird() const;

  /**
   * @brief Checks if the bird collides with this pipe
   * 
   * @param bird_y The bird's current y-position
   * @param bird_radius The bird's radius for collision detection
   * @return bool True if collision occurs with either pipe segment
   */
  bool check_collision(float bird_y, float bird_radius) const;

 private:
  static constexpr float kPipeWidth = 80.0f;         ///< Width of the pipe segments
  static constexpr float kPipeGap = 200.0f;         ///< Vertical gap between pipes
  static constexpr float kPipeSpeed = 3.0f;         ///< Pixels moved per frame
  static constexpr float kPipeXStart = 600.0f;      ///< Starting x position of new pipes
  static constexpr float kPipeHeightMin = 50.0f;    ///< Minimum height for pipe segments
  static constexpr float kPipeHeightMax = 400.0f;   ///< Maximum height for pipe segments
  
  float x_position_;      ///< Current x-coordinate of the pipe
  float top_pipe_height_; ///< Height of the top pipe segment
  float bottom_pipe_y_;   ///< Y-coordinate of the bottom pipe segment's top
  bool passed_bird_;      ///< Flag indicating if bird has passed this pipe
};

#endif  // INCLUDE_PIPE_H_