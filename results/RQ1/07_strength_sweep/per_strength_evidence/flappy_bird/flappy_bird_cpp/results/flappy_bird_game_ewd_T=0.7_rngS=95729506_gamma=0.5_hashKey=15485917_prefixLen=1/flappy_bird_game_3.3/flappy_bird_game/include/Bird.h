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

/// @brief Represents the bird in the Flappy Bird game
class Bird {
 public:
  /// @brief Default constructor
  Bird();

  /// @brief Makes the bird flap its wings
  void flap();

  /// @brief Updates the bird's position due to gravity
  void fall();

  /// @brief Gets the current y position of the bird
  /// @return y position as float
  float get_y_position() const;

  /// @brief Gets the current y velocity of the bird
  /// @return y velocity as float
  float get_y_velocity() const;

 private:
  /// @brief Current y position of the bird
  float y_position_;

  /// @brief Current y velocity of the bird
  float y_velocity_;
};

#endif  // INCLUDE_BIRD_H_