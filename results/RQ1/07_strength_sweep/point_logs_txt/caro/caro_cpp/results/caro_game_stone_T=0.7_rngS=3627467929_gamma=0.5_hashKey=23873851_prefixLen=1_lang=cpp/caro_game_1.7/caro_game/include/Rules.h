#ifndef RULES_H
#define RULES_H

#include "Player.h"
#include <array>

class Rules {
public:
    /**
     * Constructor for Rules
     */
    Rules();

    /**
     * Destructor for Rules
     */
    ~Rules();

    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;

    /**
     * Update the game state with a player's move
     * @param player The player who made the move
     * @param position The position where the mark was placed
     */
    void update_state(const Player& player, int position);

private:
    // 3x3 board representation
    static const int BOARD_SIZE = 9;
    std::array<bool, BOARD_SIZE> board_;

    /**
     * Check if the specified player has won
     * @param player The player to check for win
     * @return true if the player has won, false otherwise
     */
    bool check_winner(const Player& player) const;

    /**
     * Check all possible winning combinations
     * @return true if any winning combination is found, false otherwise
     */
    bool check_winning_combinations() const;
};

#endif // RULES_H