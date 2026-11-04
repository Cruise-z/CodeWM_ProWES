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

#ifndef INCLUDE_BIRD_H_
#define INCLUDE_BIRD_H_

/**
 * @brief Represents the bird entity in the Flappy Bird game
 * 
 * This class handles the bird's movement, including flapping and falling physics.
 */
class Bird {
 public:
  /**
   * @brief Construct a new Bird object
   */
  Bird();

  /**
   * @brief Make the bird flap its wings
   * 
   * This method simulates the bird flapping its wings, which typically
   * causes the bird to move upward.
   */
  void flap();

  /**
   * @brief Let the bird fall due to gravity
   * 
   * This method updates the bird's position based on gravitational physics.
   */
  void fall();

  /**
   * @brief Get the current Y position of the bird
   * 
   * @return float The Y coordinate of the bird's position
   */
  float get_y_position() const;

 private:
  float y_position_;  ///< Current Y coordinate of the bird
  float velocity_;    ///< Current vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_