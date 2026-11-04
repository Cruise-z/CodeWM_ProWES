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

/// @brief Bird entity class representing the player's character in the game
class Bird {
 public:
  /// @brief Constructor for Bird entity
  Bird();

  /// @brief Makes the bird flap its wings, causing it to rise
  void flap();

  /// @brief Makes the bird fall due to gravity
  void fall();

 private:
  /// @brief Current y position of the bird
  float y_position_;

  /// @brief Vertical velocity of the bird
  float velocity_;
};

#endif  // INCLUDE_BIRD_H_