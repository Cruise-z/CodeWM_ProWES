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
Game::Game() : player1_(1), player2_(2) {
    // Initialize empty board
    board_.resize(9, 0);
}

/**
 * @brief Starts the game by initializing the game state.
 * 
 * This method sets up the initial game state and begins the game loop.
 */
void Game::start_game() {
    // Initialize the board to empty state
    for (int i = 0; i < 9; ++i) {
        board_[i] = 0;
    }
    
    std::cout << "Welcome to Tic Tac Toe!" << std::endl;
    std::cout << "Board positions are numbered 0-8:" << std::endl;
    std::cout << " 0 | 1 | 2 " << std::endl;
    std::cout << "---|---|---" << std::endl;
    std::cout << " 3 | 4 | 5 " << std::endl;
    std::cout << "---|---|---" << std::endl;
    std::cout << " 6 | 7 | 8 " << std::endl;
    std::cout << std::endl;
}

/**
 * @brief Ends the game by cleaning up resources.
 * 
 * This method performs any necessary cleanup after the game has ended.
 */
void Game::end_game() {
    std::cout << "Thanks for playing Tic Tac Toe!" << std::endl;
}