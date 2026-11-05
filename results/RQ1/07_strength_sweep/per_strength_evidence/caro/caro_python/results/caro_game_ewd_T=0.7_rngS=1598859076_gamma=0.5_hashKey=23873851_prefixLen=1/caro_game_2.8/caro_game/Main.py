"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entrypoint for the Caro game demonstration.
It constructs a CaroGame, executes the exact nine-move canonical sequence,
prints the final game status, and then exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after executing all moves.
    """
    # Create a new game with default settings (15x15 board, X starts)
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These moves form a horizontal line for X to win on the 9th move
    moves = [
        (7, 6),  # X: First move
        (7, 7),  # O: Second move
        (7, 5),  # X: Third move
        (7, 8),  # O: Fourth move
        (7, 4),  # X: Fifth move
        (7, 9),  # O: Sixth move
        (7, 3),  # X: Seventh move
        (7, 10), # O: Eighth move
        (7, 2),  # X: Ninth move (wins horizontally)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")