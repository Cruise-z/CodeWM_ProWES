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

/// @brief Bird entity class representing the player character
class Bird {
 public:
  /// @brief Default constructor initializes bird at starting position
  Bird();

  /// @brief Makes the bird flap its wings, causing it to rise
  void flap();

  /// @brief Updates the bird's position due to gravity
  void fall();

  /// @brief Gets the current Y position of the bird
  /// @return Current Y coordinate
  float GetY() const;

 private:
  /// @brief Current Y position of the bird
  float y_position_;

  /// @brief Vertical velocity of the bird
  float velocity_;
};

#endif  // INCLUDE_BIRD_H_