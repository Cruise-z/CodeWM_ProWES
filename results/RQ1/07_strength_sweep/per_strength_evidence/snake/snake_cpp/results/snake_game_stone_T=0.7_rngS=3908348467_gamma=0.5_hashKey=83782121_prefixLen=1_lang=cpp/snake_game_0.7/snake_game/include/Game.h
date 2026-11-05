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

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game lifecycle and coordinates all game components.
 * 
 * The Game class manages the main game loop and delegates responsibilities
 * to the Snake, Food, Map, and Rules components. It serves as the central
 * coordinator for all game activities.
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
     * This method contains the primary game execution logic, including
     * updating game state, handling user input, rendering the game, and
     * checking for game over conditions.
     */
    void Run();

private:
    // Game components
    std::unique_ptr<Snake> snake_;
    std::unique_ptr<Food> food_;
    std::unique_ptr<Map> map_;
    std::unique_ptr<Rules> rules_;
};

#endif  // INCLUDE_GAME_H_