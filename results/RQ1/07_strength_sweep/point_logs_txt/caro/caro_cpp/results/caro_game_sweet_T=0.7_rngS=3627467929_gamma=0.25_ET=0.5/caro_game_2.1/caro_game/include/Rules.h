#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * Rules class handles the game rules logic for Tic Tac Toe
 */
class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;
};

#endif // TICTACTOE_RULES_H