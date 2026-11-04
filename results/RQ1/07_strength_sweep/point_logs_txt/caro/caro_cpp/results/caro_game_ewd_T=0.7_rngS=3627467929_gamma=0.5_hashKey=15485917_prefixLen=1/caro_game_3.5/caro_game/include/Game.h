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
 * This class manages the overall game flow, including creating players,
 * managing game state, and coordinating between the player actions and
 * game rules.
 */
class Game {
 public:
    /**
     * @brief Constructs a new Game instance.
     * 
     * Initializes the game with two players and a rules engine.
     */
    Game();

    /**
     * @brief Starts the game execution.
     * 
     * This method orchestrates the beginning of the game, including
     * initializing game state and starting the game loop.
     */
    void start_game();

    /**
     * @brief Ends the game execution.
     * 
     * This method handles cleanup and finalization of the game session.
     */
    void end_game();

 private:
    // Players for the game
    Player player1_;
    Player player2_;
    
    // Rules engine for validating moves and determining game outcome
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_