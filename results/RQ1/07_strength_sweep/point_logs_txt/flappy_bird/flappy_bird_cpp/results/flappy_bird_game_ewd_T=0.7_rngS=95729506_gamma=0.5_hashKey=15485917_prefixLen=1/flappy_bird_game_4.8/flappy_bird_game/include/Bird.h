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
 * This class handles the bird's physical properties and behaviors
 * such as flapping and falling.
 */
class Bird {
 public:
  /**
   * @brief Constructs a new Bird object.
   * 
   * Initializes the bird with default properties including position and velocity.
   */
  Bird();

  /**
   * @brief Makes the bird flap its wings.
   * 
   * This method applies an upward force to the bird, causing it to rise
   * when flapping occurs.
   */
  void flap();

  /**
   * @brief Updates the bird's position based on gravity and velocity.
   * 
   * This method simulates the natural falling motion of the bird due to gravity.
   */
  void fall();

  /**
   * @brief Gets the current y-position of the bird.
   * 
   * @return float The y-coordinate of the bird's position.
   */
  float get_y_position() const;

 private:
  float y_position_;  ///< Current vertical position of the bird
  float velocity_;    ///< Current vertical velocity of the bird
};

#endif  // INCLUDE_BIRD_H_