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

// Forward declarations to avoid circular dependency
class Player;

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if the game has been won by either player
  // @return: true if there is a winner, false otherwise
  bool check_win() const;

  // Set the players for the rules to check against
  // @param player1: Reference to the first player
  // @param player2: Reference to the second player
  void set_players(const Player& player1, const Player& player2);

 private:
  // Internal representation of the players
  const Player* player1_;
  const Player* player2_;

  // Helper method to check if a specific player has won
  // @param player: Reference to the player to check
  // @return: true if player has won, false otherwise
  bool check_win_for_player(const Player& player) const;

  // Helper method to check if three marks form a winning line
  // @param pos1: First position
  // @param pos2: Second position
  // @param pos3: Third position
  // @param player: Player to check for
  // @return: true if all three positions belong to the player, false otherwise
  static bool check_line(int pos1, int pos2, int pos3, const Player& player);
};

#endif  // INCLUDE_RULES_H_