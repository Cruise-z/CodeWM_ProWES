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

#ifndef INCLUDE_GAME_H_
#define INCLUDE_GAME_H_

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

/**
 * @brief Orchestrates the overall game lifecycle.
 * 
 * The Game class manages the interaction between the snake, food,
 * map, and rules components. It coordinates the game loop and
 * maintains the game state.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including the snake, food,
   * map, and rules.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This method controls the flow of the game, including updating
   * game state, checking for collisions, and handling user input.
   * The game continues until a game-over condition is met.
   */
  void run();

 private:
  Snake snake_;           ///< The game's snake entity
  Food food_;             ///< The game's food entity
  Map map_;               ///< The game's map/entity
  Rules rules_;           ///< The game's rules engine
};

#endif  // INCLUDE_GAME_H_