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
 * The Bird class handles the bird's physics including flapping and falling.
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
   * This method simulates the bird flapping its wings, which typically
   * results in an upward movement or change in velocity.
   */
  void flap();

  /**
   * @brief Updates the bird's position due to gravity.
   * 
   * This method applies gravitational force to the bird, causing it to
   * fall downward over time.
   */
  void fall();

 private:
  // Private members can be added here if needed for implementation
  // For now, keeping it minimal as per the interface design
};

#endif  // INCLUDE_BIRD_H_