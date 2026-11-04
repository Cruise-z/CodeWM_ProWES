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
 * The Game class serves as the central coordinator for the Snake game. It
 * manages the lifecycle of the game, including initialization, updating game
 * state, and rendering the game world. It holds references to all major game
 * components and delegates responsibilities to them.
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
   * Executes the primary game loop which handles input, updates game state,
   * checks for collisions, and renders the game world until the game ends.
   * 
   * @throws std::exception If an error occurs during game execution.
   */
  void Run();

 private:
  // Game components
  Snake snake_;
  Food food_;
  Map map_;
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_