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
   * @brief Constructs a new Bird object
   * 
   * Initializes the bird with default starting position and velocity.
   */
  Bird();

  /**
   * @brief Makes the bird flap its wings
   * 
   * This method applies an upward force to the bird, causing it to rise.
   */
  void flap();

  /**
   * @brief Updates the bird's position based on gravity
   * 
   * This method simulates the effect of gravity on the bird's movement.
   */
  void fall();

  /**
   * @brief Gets the current Y position of the bird
   * 
   * @return float The bird's vertical position
   */
  float get_y_position() const;

  /**
   * @brief Gets the current Y velocity of the bird
   * 
   * @return float The bird's vertical velocity
   */
  float get_y_velocity() const;

 private:
  static constexpr float kGravity = 0.5f;     ///< Acceleration due to gravity
  static constexpr float kFlapForce = -8.0f;  ///< Upward force applied when flapping
  static constexpr float kDefaultYPos = 250.0f; ///< Default starting Y position
  static constexpr float kDefaultYVel = 0.0f;   ///< Default starting Y velocity

  float y_position_;  ///< Current vertical position of the bird
  float y_velocity_;  ///< Current vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_