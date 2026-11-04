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

    // Check if there is a winner in the current game state
    // Returns: true if there is a winner, false otherwise
    bool check_win() const;
};

#endif // RULES_H