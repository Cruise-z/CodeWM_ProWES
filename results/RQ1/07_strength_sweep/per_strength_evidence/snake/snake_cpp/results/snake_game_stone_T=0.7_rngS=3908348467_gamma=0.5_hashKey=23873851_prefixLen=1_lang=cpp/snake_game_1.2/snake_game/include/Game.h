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
 * @brief Game orchestrates the main game loop and coordinates all game components.
 * 
 * The Game class is responsible for managing the overall game state, including
 * initializing game components, running the main game loop, and handling game events.
 * It acts as the central coordinator between the Snake, Food, Map, and Rules classes.
 */
class Game {
 public:
  /**
   * @brief Construct a new Game object.
   * 
   * Initializes all game components including the snake, food, map, and rules.
   * Sets up the initial game state.
   */
  Game();

  /**
   * @brief Destroy the Game object.
   * 
   * Cleans up any resources managed by the game.
   */
  ~Game() = default;

  /**
   * @brief Run the main game loop.
   * 
   * Executes the game loop which handles input, updates game state,
   * checks collisions, and renders the game.
   * 
   * This method continues running until the game ends.
   */
  void run();

 private:
  // Game components
  Snake snake_;
  Food food_;
  Map map_;
  Rules rules_;

  // Game state
  bool game_over_;
};

#endif  // INCLUDE_GAME_H_