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

#ifndef INCLUDE_GAMEENGINE_H_
#define INCLUDE_GAMEENGINE_H_

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/// @brief Main game engine that orchestrates the game loop and components
class GameEngine {
 public:
  /// @brief Constructor initializes game components
  GameEngine();

  /// @brief Runs the main game loop
  void run();

 private:
  /// @brief Tank entity in the game
  Tank tank_;

  /// @brief Projectile entity in the game
  Projectile projectile_;

  /// @brief Scoring system for the game
  Score score_;
};

#endif  // INCLUDE_GAMEENGINE_H_