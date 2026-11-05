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

#include <vector>
#include "Player.h"
#include "Rules.h"

/**
 * @brief Orchestrates the Tic Tac Toe game logic.
 * 
 * This class manages the overall game flow, including creating players,
 * managing game state, and coordinating player actions and rule checking.
 */
class Game {
 public:
    /**
     * @brief Constructs a new Game object.
     * 
     * Initializes two players and a rules engine.
     */
    Game();

    /**
     * @brief Starts the game by initializing the game state.
     * 
     * This method sets up the initial game state and begins the game loop.
     */
    void start_game();

    /**
     * @brief Ends the game by cleaning up resources.
     * 
     * This method performs any necessary cleanup after the game has ended.
     */
    void end_game();

 private:
    Player player1_;      /**< First player in the game */
    Player player2_;      /**< Second player in the game */
    Rules rules_;         /**< Rules engine for validating moves and detecting wins */
    std::vector<int> board_; /**< Current state of the game board (size 9) */
};

#endif  // INCLUDE_GAME_H_