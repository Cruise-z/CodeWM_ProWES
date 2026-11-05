#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules();
    ~Rules();

    // Check if there is a winner
    bool check_win() const;
};

#endif // RULES_H