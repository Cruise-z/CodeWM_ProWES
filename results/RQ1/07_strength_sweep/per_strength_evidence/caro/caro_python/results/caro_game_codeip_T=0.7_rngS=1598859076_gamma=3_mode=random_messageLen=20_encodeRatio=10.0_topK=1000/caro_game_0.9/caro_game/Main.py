"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win for player X, then prints the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Moves are hardcoded to ensure deterministic behavior
    moves = [
        (7, 3),  # X places at (7,3)
        (7, 4),  # O places at (7,4)
        (7, 2),  # X places at (7,2)
        (7, 5),  # O places at (7,5)
        (7, 1),  # X places at (7,1)
        (7, 6),  # O places at (7,6)
        (7, 0),  # X places at (7,0)
        (7, 7),  # O places at (7,7)
        (7, 8),  # X places at (7,8) - completes 5-in-a-row
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demonstration
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")