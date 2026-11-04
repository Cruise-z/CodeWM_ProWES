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
 * @brief Orchestrates the overall game lifecycle.
 * 
 * The Game class manages the coordination between the snake, food,
 * map, and rules components. It handles the main game loop and
 * delegates specific tasks to the appropriate domain entities.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes all game components including the snake, food,
     * map, and rules.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which continuously updates the game state,
     * processes user input, and renders the game.
     */
    void run();

private:
    Snake snake_;           ///< The game's snake entity.
    Food food_;             ///< The game's food entity.
    Map map_;               ///< The game's map/entity.
    Rules rules_;           ///< The game's rule engine.
};

#endif  // INCLUDE_GAME_H_