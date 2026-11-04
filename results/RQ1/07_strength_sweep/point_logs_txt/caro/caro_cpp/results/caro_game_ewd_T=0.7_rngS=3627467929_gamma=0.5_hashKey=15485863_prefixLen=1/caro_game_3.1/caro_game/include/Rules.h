#ifndef RULES_H
#define RULES_H

// Forward declaration to avoid circular dependency
class Board;

class Rules {
public:
    // Check if there is a winning condition on the board
    // Returns true if a player has won, false otherwise
    bool check_win();
    
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
};

#endif // RULES_H