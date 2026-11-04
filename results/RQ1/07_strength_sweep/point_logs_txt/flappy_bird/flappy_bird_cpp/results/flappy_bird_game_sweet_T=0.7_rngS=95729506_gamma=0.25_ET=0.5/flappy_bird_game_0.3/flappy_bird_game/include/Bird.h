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
 * @brief Bird entity in the Flappy Bird game
 * 
 * This class represents the bird character in the game, handling its movement
 * and physics such as flapping and falling.
 */
class Bird {
 public:
  /**
   * @brief Construct a new Bird object
   */
  Bird();

  /**
   * @brief Make the bird flap its wings
   * 
   * This method simulates the bird flapping its wings, which causes it to
   * move upward briefly.
   */
  void flap();

  /**
   * @brief Let the bird fall due to gravity
   * 
   * This method applies gravity to the bird, making it fall downward.
   */
  void fall();

 private:
  float position_;  ///< Current vertical position of the bird
  float velocity_;  ///< Current vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_