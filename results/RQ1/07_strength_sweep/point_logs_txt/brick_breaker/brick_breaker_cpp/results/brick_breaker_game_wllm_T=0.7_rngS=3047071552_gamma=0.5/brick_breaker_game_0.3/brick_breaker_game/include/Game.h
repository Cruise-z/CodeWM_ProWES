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

/// @file include/Game.h
/// @brief Interface for the Game orchestration class.

#ifndef INCLUDE_GAME_H_
#define INCLUDE_GAME_H_

#include <string>

/// @brief Game class orchestrates the main game loop and interactions
/// between game entities.
class Game {
 public:
  /// @brief Constructs a new Game object.
  Game();

  /// @brief Destroys the Game object.
  ~Game();

  /// @brief Runs the main game loop.
  /// @return Exit status of the game.
  int run();

 private:
  // Game components
  class Ball ball_;
  class Paddle paddle_;
  class Brick brick_;
  class Collision collision_;
  class Score score_;
};

#endif  // INCLUDE_GAME_H_