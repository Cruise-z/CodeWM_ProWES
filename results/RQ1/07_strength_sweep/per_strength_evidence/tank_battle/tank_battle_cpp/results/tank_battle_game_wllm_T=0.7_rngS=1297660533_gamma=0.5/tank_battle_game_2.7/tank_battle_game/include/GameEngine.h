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
/// This file declares the GameEngine class which orchestrates the game loop
/// and manages the interaction between game entities.

#ifndef INCLUDE_GAMEENGINE_H_
#define INCLUDE_GAMEENGINE_H_

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/// @brief The main game engine class.
/// This class handles the game loop and coordinates the behavior of
/// tanks, projectiles, and the scoring system.
class GameEngine {
 public:
  /// @brief Constructs a new GameEngine instance.
  GameEngine();

  /// @brief Runs the main game loop.
  /// This method orchestrates the game flow, including updating tank positions,
  /// handling tank firing, moving projectiles, checking collisions, and updating
  /// the score.
  void run();

 private:
  /// @brief The tank entity in the game.
  Tank tank_;

  /// @brief The projectile entity in the game.
  Projectile projectile_;

  /// @brief The scoring system for the game.
  Score score_;
};

#endif  // INCLUDE_GAMEENGINE_H_