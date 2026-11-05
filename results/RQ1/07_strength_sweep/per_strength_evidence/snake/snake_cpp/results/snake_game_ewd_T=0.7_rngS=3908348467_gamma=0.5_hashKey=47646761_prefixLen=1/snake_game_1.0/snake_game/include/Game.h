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

#include <memory>
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/**
 * @brief Orchestrates the overall game flow and coordinates game components.
 * 
 * The Game class manages the lifecycle of the snake game, including initializing
 * game components, running the main game loop, and handling game state transitions.
 * It acts as the central coordinator between the Snake, Food, Map, and Rules classes.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components with default settings.
   * The game map size is set to 20x20 cells by default.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * Executes the game loop which handles input, updates game state,
   * and renders the game display until the game ends.
   * 
   * @throws std::exception if an error occurs during game execution.
   */
  void Run();

 private:
  /// The snake entity in the game
  Snake snake_;
  
  /// The food item in the game
  Food food_;
  
  /// The game map defining boundaries and rendering
  Map map_;
  
  /// Rules engine for game logic and state transitions
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_