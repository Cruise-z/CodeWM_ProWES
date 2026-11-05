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
 * This class coordinates the interaction between the snake, food, map, and rules
 * to implement the core game loop and state management.
 */
class Game {
 public:
    /**
     * @brief Constructs a new Game instance with default components.
     * 
     * Initializes the game with a default map size, snake starting position,
     * and food placement.
     */
    Game();

    /**
     * @brief Runs the main game loop until the game ends.
     * 
     * This method orchestrates the game flow by updating the snake's position,
     * checking for collisions and food consumption, generating new food when
     * needed, and drawing the updated game state.
     */
    void run();

 private:
    Snake snake_;           ///< The snake entity in the game
    Food food_;             ///< The food item in the game
    Map map_;               ///< The game map with boundaries
    Rules rules_;           ///< The game rules for collision detection and state transitions
};

#endif  // INCLUDE_GAME_H_