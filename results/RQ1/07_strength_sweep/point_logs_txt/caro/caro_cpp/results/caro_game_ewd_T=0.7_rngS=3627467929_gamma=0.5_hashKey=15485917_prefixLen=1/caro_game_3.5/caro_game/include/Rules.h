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
 * @brief Implements the rules and win conditions for the Tic Tac Toe game.
 * 
 * This class contains the logic for determining if a player has won,
 * if the game is a tie, and other game rules.
 */
class Rules {
 public:
    /**
     * @brief Checks if there is a winner in the current game state.
     * 
     * This method evaluates the current board state to determine if
     * a player has won by getting three of their marks in a row,
     * column, or diagonal.
     * 
     * @return bool True if there is a winner, false otherwise
     */
    bool check_win() const;

    /**
     * @brief Checks if the game is a tie.
     * 
     * This method determines if the game has ended in a tie,
     * meaning all positions are filled and no player has won.
     * 
     * @return bool True if the game is a tie, false otherwise
     */
    bool check_tie() const;
};

#endif  // INCLUDE_RULES_H_