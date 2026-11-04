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
 * @brief Implements the rules of the Tic-Tac-Toe game
 * 
 * This class contains all the logic for determining game outcomes
 * such as win conditions and board status.
 */
class Rules {
 public:
  /**
   * @brief Construct a new Rules object
   */
  Rules();

  /**
   * @brief Destroy the Rules object
   */
  ~Rules();

  /**
   * @brief Check if the specified player has won the game
   * 
   * @param board An array representing the current state of the board (size 9)
   *              Each element represents a position (0-8) where:
   *              0 = empty, 1 = player 1's mark, 2 = player 2's mark
   * @param player_id The ID of the player to check for a win (1 or 2)
   * @return true if the specified player has won, false otherwise
   */
  bool check_win(const int board[9], int player_id) const;
};

#endif  // INCLUDE_RULES_H_