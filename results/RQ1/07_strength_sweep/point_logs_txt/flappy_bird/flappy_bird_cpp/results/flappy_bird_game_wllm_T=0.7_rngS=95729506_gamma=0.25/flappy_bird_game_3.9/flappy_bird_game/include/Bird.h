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
 * This class encapsulates the bird's movement logic, including flapping
 * and falling behaviors.
 */
class Bird {
 public:
  /**
   * @brief Initializes a new Bird instance.
   */
  Bird();

  /**
   * @brief Makes the bird flap its wings, causing it to rise.
   * 
   * This method should be called when the player triggers the jump action.
   */
  void flap();

  /**
   * @brief Causes the bird to fall due to gravity.
   * 
   * This method should be called each frame to simulate the effect of gravity.
   */
  void fall();

 private:
  // Internal state for the bird's position and velocity
  float position_;
  float velocity_;
};

#endif  // INCLUDE_BIRD_H_