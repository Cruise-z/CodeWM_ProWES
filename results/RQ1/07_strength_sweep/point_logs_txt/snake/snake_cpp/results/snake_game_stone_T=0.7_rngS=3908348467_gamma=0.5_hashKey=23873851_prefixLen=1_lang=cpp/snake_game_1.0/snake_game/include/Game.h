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
 * @brief Orchestrates the overall game flow and state management.
 * 
 * The Game class is responsible for coordinating all game components,
 * managing the game loop, and handling the overall game state transitions.
 * It acts as the central hub that connects the Snake, Food, Map, and Rules
 * components together.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including the snake, food, map, and rules.
   * Sets up the initial game state.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This method contains the primary game execution logic, including:
   * - Processing user input
   * - Updating game state
   * - Rendering the game display
   * - Checking for game over conditions
   * 
   * The method continues running until the game reaches a terminal state.
   */
  void Run();

 private:
  // Game components
  Snake snake_;
  Food food_;
  Map map_;
  Rules rules_;

  // Game state variables
  bool is_game_over_;
  bool is_paused_;
};

#endif  // INCLUDE_GAME_H_