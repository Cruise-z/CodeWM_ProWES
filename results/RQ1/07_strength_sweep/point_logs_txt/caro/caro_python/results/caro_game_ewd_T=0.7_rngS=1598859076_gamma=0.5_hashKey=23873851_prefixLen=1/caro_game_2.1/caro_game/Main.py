"""Entry point for the Caro game demonstration.

This module executes the canonical nine-move sequence to demonstrate
a horizontal win scenario in the Caro (Gomoku) game. It constructs
a CaroGame, performs the moves, and prints the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win demonstration.

    This function creates a CaroGame with default settings (15x15 board,
    X as first player), then plays the exact sequence of moves that leads
    to a horizontal win for X on the ninth move. The game state is returned
    for inspection by tests.

    Returns:
        The CaroGame instance in its final state after the demo sequence
    """
    # Construct the game with default parameters
    game = CaroGame()
    
    # Execute the canonical nine-move horizontal win sequence
    # These moves create a horizontal line of 5 X's in the top row
    moves = [
        (0, 0),  # X first move
        (1, 0),  # O second move
        (0, 1),  # X third move
        (1, 1),  # O fourth move
        (0, 2),  # X fifth move
        (1, 2),  # O sixth move
        (0, 3),  # X seventh move
        (1, 3),  # O eighth move
        (0, 4),  # X ninth move - creates horizontal win
    ]
    
    # Play the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")