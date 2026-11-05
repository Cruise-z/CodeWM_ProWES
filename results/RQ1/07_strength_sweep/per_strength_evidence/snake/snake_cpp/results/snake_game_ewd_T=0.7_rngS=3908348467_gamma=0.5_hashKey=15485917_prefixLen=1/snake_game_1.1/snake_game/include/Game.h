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
 * The Game class manages the lifecycle of the Snake game, coordinating
 * between the Snake, Food, Map, and Rules components to implement
 * the core game mechanics.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance with default dimensions.
   * 
   * Initializes the game with a standard 20x20 game map.
   */
  Game();

  /**
   * @brief Constructs a new Game instance with custom dimensions.
   * 
   * @param width The width of the game map
   * @param height The height of the game map
   */
  Game(int width, int height);

  /**
   * @brief Runs the main game loop.
   * 
   * This method orchestrates the game flow by repeatedly calling
   * update and render methods until the game ends.
   */
  void run();

 private:
  /** @brief The game map that defines the playing field */
  Map map_;
  
  /** @brief The snake entity that the player controls */
  Snake snake_;
  
  /** @brief The food item that the snake can consume */
  Food food_;
  
  /** @brief The rules engine that governs game logic */
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_