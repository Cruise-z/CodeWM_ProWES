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
 * @brief Orchestrates the Snake game by managing game components.
 * 
 * This class serves as the central coordinator for the Snake game,
 * handling the initialization, execution, and cleanup of game components.
 * It delegates specific responsibilities to the Snake, Food, Map, and Rules classes.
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
     * Executes the primary game loop which handles user input,
     * updates game state, and renders the game screen until the game ends.
     * 
     * @throws std::runtime_error If the game encounters an unrecoverable error.
     */
    void run();

 private:
    /// @brief The snake entity in the game
    Snake snake_;
    
    /// @brief The food item in the game
    Food food_;
    
    /// @brief The game map defining boundaries and rendering
    Map map_;
    
    /// @brief The rules engine for game logic and state transitions
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_