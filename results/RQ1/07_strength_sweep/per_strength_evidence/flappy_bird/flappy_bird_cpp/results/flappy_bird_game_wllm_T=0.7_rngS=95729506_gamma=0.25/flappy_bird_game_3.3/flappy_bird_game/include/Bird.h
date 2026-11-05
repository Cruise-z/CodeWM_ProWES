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
 * This class encapsulates the behavior of the bird, including flapping
 * and falling mechanics. It manages the bird's vertical position and
 * velocity to simulate realistic movement.
 */
class Bird {
 public:
  /**
   * @brief Construct a new Bird object.
   * 
   * Initializes the bird with default position and velocity values.
   */
  Bird();

  /**
   * @brief Make the bird flap upward.
   * 
   * This method simulates the bird flapping its wings, which causes it
   * to move upward in the game.
   */
  void flap();

  /**
   * @brief Make the bird fall due to gravity.
   * 
   * This method applies gravitational force to the bird, causing it to
   * fall downward.
   */
  void fall();

 private:
  float position_;  ///< Vertical position of the bird
  float velocity_;  ///< Vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_