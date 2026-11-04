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
 * The Game class manages the lifecycle of the snake game, including:
 * - Initializing game components
 * - Running the main game loop
 * - Handling game state transitions
 * - Coordinating interactions between snake, food, map, and rules
 */
class Game {
 public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components with default settings.
     * Sets up the game map, snake, food, and rules.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which handles:
     * - Snake movement
     * - Food generation and consumption
     * - Collision detection
     * - Game state updates
     * 
     * This method continues running until the game ends.
     */
    void run();

 private:
    /// @brief The snake entity in the game
    Snake snake_;
    
    /// @brief The food item in the game
    Food food_;
    
    /// @brief The game map defining boundaries
    Map map_;
    
    /// @brief The rules engine for game logic
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_