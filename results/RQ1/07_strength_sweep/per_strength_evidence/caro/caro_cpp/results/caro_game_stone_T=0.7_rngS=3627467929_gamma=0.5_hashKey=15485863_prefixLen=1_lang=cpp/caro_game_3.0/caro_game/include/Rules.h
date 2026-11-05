#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a winner
    bool check_win() const;

private:
    // Internal representation of the board state
    // Using a simple array to track which positions are occupied
    static const int BOARD_SIZE = 9;
    bool board_[BOARD_SIZE];
};

#endif // RULES_H