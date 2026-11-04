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
 * @brief Orchestrates the overall game flow and coordinates game components.
 * 
 * The Game class manages the lifecycle of the snake game, including
 * initializing game components, running the main game loop, and handling
 * game state transitions.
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
   * This method orchestrates the game flow by updating game state,
   * checking for collisions, handling food consumption, and rendering
   * the game screen until the game ends.
   */
  void Run();

 private:
  Snake snake_;           ///< The snake entity in the game
  Food food_;             ///< The food item in the game
  Map map_;               ///< The game map/boundary
  Rules rules_;           ///< The game rules engine
};

#endif  // INCLUDE_GAME_H_