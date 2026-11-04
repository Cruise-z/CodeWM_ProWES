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
 * @brief Represents the Flappy Bird character
 * 
 * This class handles the bird's movement, including flapping and falling physics.
 */
class Bird {
 public:
  /**
   * @brief Constructs a new Bird object
   * 
   * Initializes the bird at the starting position with zero velocity.
   */
  Bird();

  /**
   * @brief Makes the bird flap upward
   * 
   * This method applies an upward impulse to the bird, simulating a flap.
   */
  void flap();

  /**
   * @brief Updates the bird's position based on gravity
   * 
   * Applies gravitational acceleration to the bird's velocity and updates its position.
   */
  void fall();

  /**
   * @brief Gets the current y-position of the bird
   * 
   * @return float The y-coordinate of the bird's position
   */
  float get_y_position() const;

  /**
   * @brief Gets the current velocity of the bird
   * 
   * @return float The vertical velocity of the bird
   */
  float get_velocity() const;

 private:
  static constexpr float kGravity = 0.5f;      ///< Acceleration due to gravity
  static constexpr float kFlapImpulse = -8.0f; ///< Velocity change from a flap
  static constexpr float kInitialY = 250.0f;   ///< Initial y position of the bird
  
  float y_position_; ///< Current y-coordinate of the bird
  float velocity_;   ///< Current vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_