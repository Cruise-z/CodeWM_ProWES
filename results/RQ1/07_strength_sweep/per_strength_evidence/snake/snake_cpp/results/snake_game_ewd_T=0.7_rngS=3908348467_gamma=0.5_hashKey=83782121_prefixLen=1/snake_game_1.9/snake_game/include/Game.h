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
 * @brief Orchestrates the overall game flow and coordinates all game components.
 * 
 * The Game class serves as the central coordinator of the Snake game. It manages
 * the lifecycle of the game, coordinates interactions between the snake, food,
 * map, and rules, and handles the main game loop.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance with default components.
     * 
     * Initializes all game components including the snake, food, map, and rules.
     * Sets up the initial game state.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the primary game loop which handles input, updates game state,
     * checks for collisions, and renders the game.
     * 
     * @throws std::exception If an error occurs during game execution
     */
    void run();

private:
    /// @brief The snake entity in the game
    Snake snake_;
    
    /// @brief The food item in the game
    Food food_;
    
    /// @brief The game map and boundaries
    Map map_;
    
    /// @brief The game rules and state transition logic
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_