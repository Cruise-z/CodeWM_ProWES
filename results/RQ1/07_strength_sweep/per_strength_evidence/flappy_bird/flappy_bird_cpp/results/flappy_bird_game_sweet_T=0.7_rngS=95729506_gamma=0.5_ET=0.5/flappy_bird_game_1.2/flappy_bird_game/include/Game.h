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

/// @file Game.h
/// @brief Interface for the Flappy Bird game orchestration.

#ifndef INCLUDE_GAME_H_
#define INCLUDE_GAME_H_

#include <memory>
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/// @brief Main game class that orchestrates the Flappy Bird game.
class Game {
 public:
  /// @brief Constructs a new Game instance.
  Game();

  /// @brief Destroys the Game instance.
  ~Game();

  /// @brief Runs the main game loop.
  void run();

 private:
  /// @brief The bird entity in the game.
  Bird bird_;

  /// @brief The pipe entity in the game.
  Pipe pipe_;

  /// @brief The score tracking system.
  Score score_;
};

#endif  // INCLUDE_GAME_H_