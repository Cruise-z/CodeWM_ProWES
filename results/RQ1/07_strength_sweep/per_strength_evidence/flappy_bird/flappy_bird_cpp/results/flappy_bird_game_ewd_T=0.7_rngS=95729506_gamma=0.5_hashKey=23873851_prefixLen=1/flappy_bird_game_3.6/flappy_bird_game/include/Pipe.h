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
 */
class Pipe {
 public:
  /**
   * @brief Constructs a new Pipe object.
   */
  Pipe();

  /**
   * @brief Moves the pipe horizontally to the left.
   */
  void move();

  /**
   * @brief Generates a new pipe at a random vertical position.
   */
  void generate();

  /**
   * @brief Gets the current x-coordinate of the pipe.
   * 
   * @return float The x-coordinate of the pipe.
   */
  float getX() const;

  /**
   * @brief Gets the current y-coordinate of the top pipe.
   * 
   * @return float The y-coordinate of the top pipe.
   */
  float getTopY() const;

  /**
   * @brief Gets the height of the top pipe.
   * 
   * @return float The height of the top pipe.
   */
  float getTopHeight() const;

  /**
   * @brief Gets the y-coordinate of the bottom pipe.
   * 
   * @return float The y-coordinate of the bottom pipe.
   */
  float getBottomY() const;

  /**
   * @brief Gets the height of the bottom pipe.
   * 
   * @return float The height of the bottom pipe.
   */
  float getBottomHeight() const;

  /**
   * @brief Checks if the pipe has moved off the screen.
   * 
   * @return bool True if the pipe is off-screen, false otherwise.
   */
  bool isOffScreen() const;

  /**
   * @brief Checks if the bird has passed the pipe.
   * 
   * @param bird_x The x-coordinate of the bird.
   * @return bool True if the bird has passed the pipe, false otherwise.
   */
  bool hasPassed(float bird_x) const;

 private:
  float x_;
  float top_y_;
  float top_height_;
  float bottom_y_;
  float bottom_height_;
  static constexpr float kSpeed_ = 3.0f;
  static constexpr float kWidth_ = 80.0f;
  static constexpr float kGap_ = 200.0f;
  static constexpr float kMinHeight_ = 50.0f;
  static constexpr float kMaxHeight_ = 400.0f;
};

#endif  // INCLUDE_PIPE_H_