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
 * @brief Orchestrates the overall game flow and manages game components.
 * 
 * The Game class is responsible for coordinating the interaction between
 * the Snake, Food, Map, and Rules components. It manages the game loop,
 * updates game state, and handles the overall flow of the game.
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
     * Executes the primary game loop which handles user input, updates game
     * state, renders the game, and checks for game over conditions.
     * This method will continue running until the game ends.
     */
    void Run();

 private:
    /** @brief The snake object representing the player's character. */
    Snake snake_;
    
    /** @brief The food object that the snake can consume. */
    Food food_;
    
    /** @brief The game map defining the boundaries and playing field. */
    Map map_;
    
    /** @brief The rules engine that governs game logic and state transitions. */
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_