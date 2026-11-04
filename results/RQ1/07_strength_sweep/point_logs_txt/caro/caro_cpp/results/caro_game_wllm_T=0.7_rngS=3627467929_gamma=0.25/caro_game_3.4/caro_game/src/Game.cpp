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

#include "Game.h"
#include <iostream>

// Constructor initializes the game state
Game::Game() : board_{} {
    // Initialize board with default values (0 represents empty spot)
    for (auto& cell : board_) {
        cell = 0;
    }
}

// Starts the game by initializing players and rules
void Game::start_game() {
    std::cout << "Game started!" << std::endl;
    // In a more complex implementation, this might involve
    // initializing game state, starting a game loop, etc.
}

// Ends the game and cleans up resources
void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
    // In a more complex implementation, this might involve
    // cleaning up game state, saving scores, etc.
}