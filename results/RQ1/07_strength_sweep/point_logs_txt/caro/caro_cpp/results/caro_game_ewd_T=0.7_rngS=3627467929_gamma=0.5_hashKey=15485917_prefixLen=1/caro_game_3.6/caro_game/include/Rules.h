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
 * @brief Implements the rules and win conditions for Tic Tac Toe.
 * 
 * This class handles the core game logic related to determining wins,
 * ties, and other rule-based outcomes of the game.
 */
class Rules {
 public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if there is a winner in the current game state.
     * 
     * This method evaluates the current board state to determine if
     * a player has won the game by getting three of their marks in a row
     * horizontally, vertically, or diagonally.
     * 
     * @return bool True if a win condition is met, false otherwise
     */
    bool check_win();
    
    /**
     * @brief Checks if the game has ended in a tie.
     * 
     * This method determines if all board positions are filled
     * and no player has won, indicating a tie/game draw.
     * 
     * @return bool True if the game is tied, false otherwise
     */
    bool check_tie();
    
    /**
     * @brief Resets the game state for a new game.
     * 
     * Clears any previous game state and prepares the rules engine
     * for a fresh game session.
     */
    void reset_game();
};

#endif  // INCLUDE_RULES_H_