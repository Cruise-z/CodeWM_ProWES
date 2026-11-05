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

/**
 * @brief Orchestrates the overall game lifecycle.
 * 
 * The Game class is responsible for coordinating the various game components:
 * Snake, Food, Map, and Rules. It manages the game loop and ensures that
 * all components interact properly according to the game's rules.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including the snake, food, map, and rules.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This method contains the primary game execution logic, including:
   * - Handling user input (in a real implementation)
   * - Updating game state
   * - Rendering the game
   * - Checking game conditions
   * 
   * The method continues running until the game ends.
   */
  void run();

 private:
  Snake snake_;      ///< The game's snake entity
  Food food_;        ///< The game's food item
  Map map_;          ///< The game's playing map
  Rules rules_;      ///< The game's rule engine
};

#endif  // INCLUDE_GAME_H_