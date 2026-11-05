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
 * @brief Represents the bird entity in the Flappy Bird game.
 * 
 * The Bird class handles the bird's physics, including flapping and falling
 * due to gravity. It manages the bird's vertical position and velocity.
 */
class Bird {
 public:
  /**
   * @brief Constructs a new Bird object with default properties.
   */
  Bird();

  /**
   * @brief Makes the bird flap its wings, causing it to move upward.
   * 
   * This method applies an upward force to the bird, counteracting gravity.
   */
  void flap();

  /**
   * @brief Applies gravity to the bird, causing it to fall.
   * 
   * This method updates the bird's velocity based on gravitational acceleration.
   */
  void fall();

 private:
  static constexpr float kGravity = 0.5f;     ///< Gravity constant affecting fall speed
  static constexpr float kFlapForce = -8.0f;  ///< Upward force applied when flapping
  static constexpr float kInitialY = 250.0f;  ///< Initial Y position of the bird
  static constexpr float kInitialVelocity = 0.0f; ///< Initial velocity of the bird

  float y_position_;   ///< Current vertical position of the bird
  float velocity_;     ///< Current vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_