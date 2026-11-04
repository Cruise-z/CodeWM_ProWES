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

/// @file include/GameEngine.h
/// @brief Header file for the GameEngine class.
/// This file declares the interface for the main game orchestration class.

#ifndef INCLUDE_GAMEENGINE_H_
#define INCLUDE_GAMEENGINE_H_

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/// @brief Main game engine class that orchestrates the game lifecycle.
class GameEngine {
 public:
  /// @brief Constructs a new GameEngine instance.
  GameEngine();

  /// @brief Runs the main game loop.
  void run();

 private:
  /// @brief Instance of the tank entity.
  Tank tank_;

  /// @brief Instance of the projectile entity.
  Projectile projectile_;

  /// @brief Instance of the scoring system.
  Score score_;
};

#endif  // INCLUDE_GAMEENGINE_H_