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
 * This class encapsulates the bird's movement logic including flapping and falling.
 */
class Bird {
 public:
  /**
   * @brief Constructor for Bird class.
   */
  Bird();

  /**
   * @brief Makes the bird flap its wings.
   * 
   * This method simulates the bird flapping its wings, which typically causes
   * the bird to move upward.
   */
  void flap();

  /**
   * @brief Makes the bird fall due to gravity.
   * 
   * This method simulates the effect of gravity pulling the bird downward.
   */
  void fall();

 private:
  // Add private members if needed for internal state management
  // For now, keeping it simple as per the interface design
};

#endif  // INCLUDE_BIRD_H_