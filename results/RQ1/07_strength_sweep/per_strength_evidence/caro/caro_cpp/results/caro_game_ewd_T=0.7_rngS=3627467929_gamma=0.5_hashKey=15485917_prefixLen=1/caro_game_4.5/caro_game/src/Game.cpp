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
#include <algorithm>
#include <iostream>

/**
 * @brief Constructs a new Game object.
 * 
 * Initializes two players and a rules engine.
 */
Game::Game() : player1_(1), player2_(2) {
    // Initialize the board with zeros (empty cells)
    board_.resize(kBoardSize, 0);
}

/**
 * @brief Starts the game by initializing the game state.
 * 
 * This method sets up the initial game state and begins the game loop.
 */
void Game::start_game() {
    // Reset the board
    std::fill(board_.begin(), board_.end(), 0);
    
    // Display initial empty board
    std::cout << "Starting new game!" << std::endl;
    std::cout << "Initial board:" << std::endl;
    // Display board (simplified for now)
    for (int i = 0; i < kBoardSize; ++i) {
        std::cout << board_[i];
        if ((i + 1) % 3 == 0) {
            std::cout << std::endl;
        } else {
            std::cout << " ";
        }
    }
    
    // In a full implementation, this would contain the game loop
    // For this simplified version, we just simulate a few moves
    player1_.place_mark(0);  // Player 1 places mark at position 0
    board_[0] = 1;
    
    player2_.place_mark(4);  // Player 2 places mark at position 4
    board_[4] = 2;
    
    player1_.place_mark(8);  // Player 1 places mark at position 8
    board_[8] = 1;
    
    std::cout << "After some moves:" << std::endl;
    for (int i = 0; i < kBoardSize; ++i) {
        std::cout << board_[i];
        if ((i + 1) % 3 == 0) {
            std::cout << std::endl;
        } else {
            std::cout << " ";
        }
    }
    
    // Check for win condition
    if (rules_.check_win(board_)) {
        std::cout << "We have a winner!" << std::endl;
    } else {
        std::cout << "No winner yet." << std::endl;
    }
}

/**
 * @brief Ends the game by cleaning up resources.
 * 
 * This method performs any necessary cleanup after the game has ended.
 */
void Game::end_game() {
    std::cout << "Ending game..." << std::endl;
    // In a more complex implementation, this might clean up memory or reset state
}