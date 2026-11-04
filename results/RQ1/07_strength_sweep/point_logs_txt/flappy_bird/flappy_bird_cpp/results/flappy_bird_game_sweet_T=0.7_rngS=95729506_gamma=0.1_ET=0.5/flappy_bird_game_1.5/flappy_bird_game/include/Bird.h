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
 * @brief Bird class represents the bird entity in the Flappy Bird game.
 * 
 * This class handles the bird's movement, including flapping and falling.
 */
class Bird {
 public:
  /**
   * @brief Constructs a new Bird object.
   */
  Bird();

  /**
   * @brief Makes the bird flap upward.
   * 
   * This method simulates the bird flapping its wings, causing it to move upward.
   */
  void flap();

  /**
   * @brief Makes the bird fall due to gravity.
   * 
   * This method simulates the bird falling naturally due to gravity.
   */
  void fall();

 private:
  static constexpr float kGravity = 0.5f;     ///< Gravity constant affecting fall speed
  static constexpr float kLift = -8.0f;       ///< Lift force when flapping
  float velocity_;                            ///< Current vertical velocity of the bird
  float position_;                            ///< Current vertical position of the bird
};

#endif  // INCLUDE_BIRD_H_