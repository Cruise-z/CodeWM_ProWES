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
 * This class contains the core logic for validating moves and determining
 * if a player has won the game based on standard Tic Tac Toe rules.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules object.
     * 
     * Initializes the rules engine with default values.
     */
    Rules();

    /**
     * @brief Checks if there is a winner in the current game state.
     * 
     * This method evaluates the current board state to determine if
     * a player has won by getting three of their marks in a row,
     * column, or diagonal.
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;
};

#endif  // INCLUDE_RULES_H_