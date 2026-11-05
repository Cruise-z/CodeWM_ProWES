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
#include "Player.h"
#include "Rules.h"

/**
 * @brief Orchestrates the Tic Tac Toe game logic.
 * 
 * This class manages the overall game flow, including initializing players,
 * managing game state, and coordinating between player actions and rule checking.
 */
class Game {
 public:
    /**
     * @brief Constructs a new Game object.
     * 
     * Initializes two players and a rules engine for the game.
     */
    Game();

    /**
     * @brief Starts the game execution.
     * 
     * This method orchestrates the game loop, including player turns and win condition checks.
     * It continues until a win condition is met or the board is full.
     */
    void start_game();

    /**
     * @brief Ends the game.
     * 
     * Cleans up any resources and prepares the game for termination.
     */
    void end_game();

 private:
    std::unique_ptr<Player> player1_;
    std::unique_ptr<Player> player2_;
    std::unique_ptr<Rules> rules_;
};

#endif  // INCLUDE_GAME_H_