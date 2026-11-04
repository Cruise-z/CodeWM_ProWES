#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid circular dependencies
class Rules;

/**
 * @brief Class that encapsulates the game rules for Tic Tac Toe
 */
class Rules {
public:
    /**
     * @brief Constructor for Rules class
     */
    Rules();
    
    /**
     * @brief Destructor for Rules class
     */
    ~Rules();
    
    /**
     * @brief Check if a player has won the game
     * @param board Array representing the current game board state (size 9)
     * @param player_id ID of the player to check for winning condition (1 or 2)
     * @return true if the specified player has won, false otherwise
     */
    bool check_win(const int board[9], int player_id) const;
};

#endif // RULES_H