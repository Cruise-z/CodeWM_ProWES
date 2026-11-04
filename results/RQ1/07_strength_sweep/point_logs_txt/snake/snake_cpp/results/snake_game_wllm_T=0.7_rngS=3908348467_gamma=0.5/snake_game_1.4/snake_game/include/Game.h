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
 * @brief Main game orchestration class.
 * 
 * This class manages the overall game lifecycle, coordinating between
 * the snake, food, map, and rules components. It handles the main game loop
 * and delegates specific responsibilities to the appropriate game modules.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object.
     * 
     * Initializes all game components including the snake, food, map, and rules.
     */
    Game();

    /**
     * @brief Destroy the Game object.
     * 
     * Cleans up any resources used by the game components.
     */
    ~Game() = default;

    /**
     * @brief Run the main game loop.
     * 
     * This method orchestrates the game execution, calling the necessary
     * methods on the game components in the correct sequence to run a full game.
     */
    void Run();

private:
    // Game components
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;

    // Game state management
    bool game_running_;
};

#endif  // INCLUDE_GAME_H_