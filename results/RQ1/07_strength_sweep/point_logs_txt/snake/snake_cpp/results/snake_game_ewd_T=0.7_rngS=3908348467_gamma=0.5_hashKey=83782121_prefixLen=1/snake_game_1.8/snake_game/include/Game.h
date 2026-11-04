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
 * The Game class serves as the central coordinator of the Snake game, managing
 * the lifecycle of the game and delegating responsibilities to specialized
 * components like Snake, Food, Map, and Rules.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components with their default settings.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * This method controls the primary game execution flow, including:
     * - Handling user input
     * - Updating game state
     * - Rendering the game display
     * - Checking for game over conditions
     * 
     * The loop continues until the game ends.
     */
    void run();

private:
    /// @brief The snake entity in the game
    Snake snake_;
    
    /// @brief The food item that the snake can consume
    Food food_;
    
    /// @brief The game map defining boundaries and display area
    Map map_;
    
    /// @brief Rules manager that handles game logic and state transitions
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_