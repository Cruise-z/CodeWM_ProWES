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
 * The Game class serves as the central coordinator for the Snake game,
 * managing the lifecycle of the game and coordinating interactions
 * between the Snake, Food, Map, and Rules components.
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
   * Executes the primary game logic loop which includes updating game state,
   * handling user input, rendering the game, and checking for game over conditions.
   * 
   * @note This method will run until the game reaches a terminal state.
   */
  void Run();

 private:
  /// The snake entity in the game
  Snake snake_;
  
  /// The food item in the game
  Food food_;
  
  /// The game map/boundary
  Map map_;
  
  /// The game rules engine
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_