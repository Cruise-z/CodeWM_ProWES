#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if there is a winner on the board
    // Returns true if there's a winner, false otherwise
    bool check_win() const;
};

#endif // RULES_H