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
 * This class handles the bird's position, gravity, and flapping behavior.
 */
class Bird {
 public:
  /**
   * @brief Default constructor
   * 
   * Initializes the bird with default position values.
   */
  Bird();

  /**
   * @brief Makes the bird flap upward
   * 
   * This method simulates the bird flapping its wings, causing it to move
   * upward in the game world.
   */
  void flap();

  /**
   * @brief Applies gravity to make the bird fall
   * 
   * This method updates the bird's position to simulate falling due to gravity.
   */
  void fall();

  /**
   * @brief Gets the current Y position of the bird
   * 
   * @return float The Y coordinate of the bird's position
   */
  float GetY() const;

 private:
  static constexpr float kDefaultYPosition = 250.0f;  ///< Default Y position
  static constexpr float kGravity = 0.5f;            ///< Gravity constant
  static constexpr float kFlapStrength = -8.0f;      ///< Flap strength
  static constexpr float kTerminalVelocity = 10.0f;  ///< Maximum falling speed

  float y_position_;  ///< Current Y position of the bird
  float velocity_;    ///< Current vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_