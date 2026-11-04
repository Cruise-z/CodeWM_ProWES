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
 * The Bird class handles the bird's physics, including flapping and falling behavior.
 */
class Bird {
 public:
  /**
   * @brief Initializes a new Bird instance.
   */
  Bird();

  /**
   * @brief Makes the bird flap its wings, causing it to move upward.
   * 
   * This method should increase the bird's vertical velocity to simulate lifting.
   */
  void flap();

  /**
   * @brief Applies gravity to the bird, causing it to fall.
   * 
   * This method should decrease the bird's vertical velocity to simulate gravitational pull.
   */
  void fall();

 private:
  float y_position_;     ///< Current vertical position of the bird
  float y_velocity_;     ///< Current vertical velocity of the bird
  static constexpr float kGravity_ = 0.5f;     ///< Gravity constant
  static constexpr float kFlapStrength_ = -8.0f; ///< Upward force when flapping
};

#endif  // INCLUDE_BIRD_H_