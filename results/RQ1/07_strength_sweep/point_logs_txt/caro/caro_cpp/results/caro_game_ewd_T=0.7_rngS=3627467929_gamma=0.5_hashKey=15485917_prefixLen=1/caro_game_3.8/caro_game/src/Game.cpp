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

/**
 * @brief Constructs a new Game object.
 * 
 * Initializes two players and a rules engine.
 */
Game::Game() : player1_(), player2_(), rules_() {
    // Initialize the board with empty cells (0 represents empty)
    board_.assign(kBoardSize, kEmptyCell);
}

/**
 * @brief Starts the game by initializing the game state.
 * 
 * This method sets up the initial game state and begins the game loop.
 */
void Game::start_game() {
    // In a more complete implementation, this would contain the main game loop
    // For now, we just initialize the board
    board_.assign(kBoardSize, kEmptyCell);
    
    std::cout << "Game started!" << std::endl;
}

/**
 * @brief Ends the game by cleaning up resources.
 * 
 * This method performs any necessary cleanup after the game has ended.
 */
void Game::end_game() {
    std::cout << "Game ended!" << std::endl;
}