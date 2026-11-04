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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

/**
 * @brief Implements the rules and win condition checking for Tic Tac Toe.
 * 
 * This class contains the core logic for determining valid moves and
 * checking if a player has won the game.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules object.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if a player has won the game.
     * 
     * Evaluates the current board state to determine if the last move
     * resulted in a win for the player who made it.
     * 
     * @return true if a player has won, false otherwise
     */
    bool check_win();
};

#endif  // INCLUDE_RULES_H_