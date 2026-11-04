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
 * This class encapsulates the bird's behavior, including flapping and falling.
 */
class Bird {
 public:
  /**
   * @brief Constructs a new Bird object.
   */
  Bird();

  /**
   * @brief Makes the bird flap its wings.
   * 
   * This method simulates the bird flapping its wings, which typically causes
   * the bird to rise slightly in the game.
   */
  void flap();

  /**
   * @brief Makes the bird fall due to gravity.
   * 
   * This method simulates the effect of gravity on the bird, causing it to
   * fall downward.
   */
  void fall();

 private:
  // The bird's vertical position
  float position_;
  
  // The bird's vertical velocity
  float velocity_;
};

#endif  // INCLUDE_BIRD_H_