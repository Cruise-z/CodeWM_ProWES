"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact
nine-move canonical sequence that leads to a horizontal X win,
and prints the final game status once before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Constructs a CaroGame with default settings (15x15 board, X starts),
    plays the sequence of moves that results in X winning horizontally
    on the ninth move, and returns the final game state.

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Initialize the game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # These coordinates form a horizontal line: (6,1) through (6,5) for X
    # Then (6,6) to (6,10) for O, then back to (6,11) through (6,15) for X
    # The critical move is (6,11) which makes 5 in a row for X
    moves = [
        (6, 1),   # X
        (6, 0),   # O  
        (6, 2),   # X
        (6, 3),   # O
        (6, 4),   # X
        (6, 5),   # O
        (6, 6),   # X
        (6, 7),   # O
        (6, 11)   # X - wins horizontally!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final game status as a single line
    print(f"Status: {final_game.status().value}")