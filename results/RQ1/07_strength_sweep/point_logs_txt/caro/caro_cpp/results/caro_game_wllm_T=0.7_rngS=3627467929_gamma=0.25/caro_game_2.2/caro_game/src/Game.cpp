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
Game::Game()
    : player1_(), player2_(), rules_(), current_player_(1) {}

// Destructor
Game::~Game() = default;

// Start the game
void Game::start_game() {
    std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
    // In a real implementation, this would contain game initialization logic
    // such as resetting the board, displaying instructions, etc.
}

// End the game
void Game::end_game() {
    std::cout << "Ending Tic-Tac-Toe game." << std::endl;
    // In a real implementation, this would contain cleanup logic
    // such as displaying final score, saving game state, etc.
}