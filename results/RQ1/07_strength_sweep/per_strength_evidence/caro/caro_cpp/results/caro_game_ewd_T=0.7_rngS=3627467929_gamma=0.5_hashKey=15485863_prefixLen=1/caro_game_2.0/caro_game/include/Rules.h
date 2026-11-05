#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
public:
    // Check if there is a win condition on the board
    // Returns true if a player has won, false otherwise
    bool check_win() const;
    
    // Default constructor
    Rules();
    
    // Destructor
    ~Rules();
};

#endif // TICTACTOE_RULES_H