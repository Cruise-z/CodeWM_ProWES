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

/// @file Bird.h
/// @brief Interface for the Flappy Bird entity.

#ifndef INCLUDE_BIRD_H_
#define INCLUDE_BIRD_H_

/// @brief Class representing the bird entity in the Flappy Bird game.
class Bird {
 public:
  /// @brief Constructs a new Bird instance.
  Bird();

  /// @brief Makes the bird flap its wings, causing it to move upward.
  void flap();

  /// @brief Causes the bird to fall due to gravity.
  void fall();

  /// @brief Gets the current vertical position of the bird.
  /// @return The y-coordinate of the bird's position.
  int getPosition() const;

 private:
  /// @brief The current vertical position of the bird.
  int position_;
};

#endif  // INCLUDE_BIRD_H_