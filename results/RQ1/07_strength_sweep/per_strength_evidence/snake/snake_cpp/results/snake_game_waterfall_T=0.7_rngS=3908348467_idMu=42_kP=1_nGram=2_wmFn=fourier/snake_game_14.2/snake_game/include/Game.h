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
 * @brief Main game orchestrator class.
 *
 * This class manages the lifecycle of the Snake game, coordinating
 * between the Snake, Food, Map, and Rules components.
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
     * Executes the game lifecycle including updating game state,
     * handling user input, and rendering the game.
     */
    void Run();

    /**
     * @brief Gets a reference to the Snake component.
     *
     * @return Reference to the Snake instance.
     */
    Snake& GetSnake();

    /**
     * @brief Gets a reference to the Food component.
     *
     * @return Reference to the Food instance.
     */
    Food& GetFood();

    /**
     * @brief Gets a reference to the Map component.
     *
     * @return Reference to the Map instance.
     */
    Map& GetMap();

    /**
     * @brief Gets a reference to the Rules component.
     *
     * @return Reference to the Rules instance.
     */
    Rules& GetRules();

 private:
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_