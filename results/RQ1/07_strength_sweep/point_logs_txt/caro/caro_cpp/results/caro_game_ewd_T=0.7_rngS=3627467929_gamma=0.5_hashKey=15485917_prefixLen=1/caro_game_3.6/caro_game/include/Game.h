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
 * @brief Orchestrates the overall game flow for Tic Tac Toe.
 * 
 * This class manages the game lifecycle, including creating players,
 * managing game rules, and coordinating player actions.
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
     * This method initiates the game loop, allowing players to make moves
     * until the game ends.
     */
    void start_game();

    /**
     * @brief Ends the game execution.
     * 
     * This method performs any necessary cleanup and finalization
     * when the game concludes.
     */
    void end_game();

 private:
    // Players for the game
    Player player1_;
    Player player2_;
    
    // Rules engine for determining game outcomes
    Rules rules_;
};

#endif  // INCLUDE_GAME_H_