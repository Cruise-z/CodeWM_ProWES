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
#include "Player.h"
#include "Rules.h"
#include <memory>

Game::Game() : player1_(std::make_unique<Player>(1)),
               player2_(std::make_unique<Player>(2)),
               rules_(std::make_unique<Rules>()) {}

Game::~Game() = default;

void Game::start_game() {
    // Initialize game state
    // In a more complex implementation, this might involve
    // setting up the board, initializing scores, etc.
}

void Game::end_game() {
    // Clean up game state
    // In a more complex implementation, this might involve
    // saving scores, displaying final results, etc.
}