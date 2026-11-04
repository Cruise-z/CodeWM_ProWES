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
 * This class manages the overall game lifecycle, coordinating
 * the Snake, Food, Map, and Rules components.
 */
class Game {
 public:
    /**
     * @brief Constructs a new Game instance.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     *
     * This method initializes the game components and enters
     * the main game loop where all game logic is processed.
     */
    void Run();

 private:
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_