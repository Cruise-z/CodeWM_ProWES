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
 * @brief Represents the bird entity in the flappy bird game
 * 
 * This class handles the bird's position, gravity, and flapping behavior
 */
class Bird {
 public:
  /**
   * @brief Construct a new Bird object
   * 
   * Initializes the bird with default starting position
   */
  Bird();

  /**
   * @brief Make the bird flap its wings
   * 
   * This action causes the bird to move upward
   */
  void flap();

  /**
   * @brief Apply gravity to the bird
   * 
   * This simulates the downward force acting on the bird
   */
  void fall();

  /**
   * @brief Get the current Y position of the bird
   * 
   * @return float The bird's Y coordinate
   */
  float getPosition() const;

 private:
  static constexpr float kInitialYPosition = 250.0f;  ///< Default starting Y position
  static constexpr float kGravity = 0.5f;            ///< Gravity constant
  static constexpr float kFlapStrength = -8.0f;      ///< Upward force when flapping
  static constexpr float kTerminalVelocity = 10.0f;  ///< Maximum falling speed

  float position_y_;  ///< Current Y position of the bird
  float velocity_y_;  ///< Current vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_