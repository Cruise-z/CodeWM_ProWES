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
 * @brief Orchestrates the overall game lifecycle and coordinates game components.
 * 
 * The Game class serves as the central coordinator for the Snake game. It manages
 * the game loop, integrates all game components (Snake, Food, Map, Rules), and
 * controls the flow of the game state.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components including Snake, Food, Map, and Rules.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the primary game loop which handles input, updates game state,
     * renders the game, and checks for game over conditions.
     */
    void run();

private:
    Snake snake_;           ///< The snake entity in the game
    Food food_;             ///< The food item in the game
    Map map_;               ///< The game map/boundary
    Rules rules_;           ///< The game rules engine
};

#endif  // INCLUDE_GAME_H_