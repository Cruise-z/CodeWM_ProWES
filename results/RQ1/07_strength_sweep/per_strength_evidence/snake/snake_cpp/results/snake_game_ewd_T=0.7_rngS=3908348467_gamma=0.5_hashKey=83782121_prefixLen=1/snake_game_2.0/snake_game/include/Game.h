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
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components including the snake, food, map, and rules.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * This method contains the primary game loop which continuously updates
     * the game state, processes input, renders the game, and checks for game
     * over conditions until the game ends.
     */
    void run();

private:
    /// @brief The snake entity in the game
    Snake snake_;
    
    /// @brief The food item that the snake can consume
    Food food_;
    
    /// @brief The game map that defines boundaries and drawing area
    Map map_;
    
    /// @brief The rules engine that governs game mechanics and state transitions
    Rules rules_;
};

#endif // INCLUDE_GAME_H_