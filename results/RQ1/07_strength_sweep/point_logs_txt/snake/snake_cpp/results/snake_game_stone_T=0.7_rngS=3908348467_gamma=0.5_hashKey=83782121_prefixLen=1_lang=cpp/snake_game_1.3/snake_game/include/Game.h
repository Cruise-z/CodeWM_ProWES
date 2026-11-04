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
 * @brief Orchestrates the overall game flow and coordinates all game components.
 * 
 * The Game class manages the lifecycle of the Snake game, including initializing
 * components, running the main game loop, and handling game state transitions.
 * It acts as the central coordinator between the Snake, Food, Map, and Rules classes.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including Snake, Food, Map, and Rules.
   * Sets up the initial game state.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * Executes the primary game loop which handles input processing,
   * updating game state, rendering, and checking for game over conditions.
   * This method continues until the game reaches a terminal state.
   */
  void Run();

 private:
  // Game components
  Snake snake_;
  Food food_;
  Map map_;
  Rules rules_;

  // Game state tracking
  bool is_running_;
};

#endif  // INCLUDE_GAME_H_