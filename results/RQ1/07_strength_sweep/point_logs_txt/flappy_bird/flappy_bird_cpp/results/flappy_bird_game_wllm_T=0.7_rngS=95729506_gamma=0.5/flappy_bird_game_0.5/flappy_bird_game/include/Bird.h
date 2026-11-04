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
/// @brief Header file for the Bird class that represents the bird entity in the game.

#ifndef INCLUDE_BIRD_H_
#define INCLUDE_BIRD_H_

/// @brief The Bird class represents the bird entity in the Flappy Bird game.
class Bird {
 public:
  /// @brief Constructs a new Bird object.
  Bird();

  /// @brief Makes the bird flap its wings.
  void flap();

  /// @brief Lets the bird fall due to gravity.
  void fall();

 private:
  /// @brief Indicates whether the bird is currently flapping.
  bool is_flapping_;

  /// @brief The vertical velocity of the bird.
  double velocity_;
};

#endif  // INCLUDE_BIRD_H_