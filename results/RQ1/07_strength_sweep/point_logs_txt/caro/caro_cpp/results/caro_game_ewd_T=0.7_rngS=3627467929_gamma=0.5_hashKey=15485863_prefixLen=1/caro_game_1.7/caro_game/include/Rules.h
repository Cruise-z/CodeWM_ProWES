#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

class Rules {
public:
    // Check if there is a win condition on the board
    // Returns true if there is a win, false otherwise
    bool check_win() const;
};

#endif // TICTACTOE_RULES_H