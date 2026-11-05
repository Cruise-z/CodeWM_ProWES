"""Entry point for the Caro game demonstration.

This module executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The game instance in its final state (X_WON)
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # These coordinates form a horizontal line for Player X
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),  # First 5 moves
        (6, 6), (8, 6), (6, 7), (8, 7)            # Next 4 moves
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