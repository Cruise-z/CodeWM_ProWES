"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, printing the final game status and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move sequence and print the final result.
    
    This function follows these steps:
    1. Create a CaroGame instance with default size (15) and X as first player.
    2. Execute exactly nine moves that result in a horizontal win for X.
    3. Print the final game status ('Status: X_WON').
    4. Exit cleanly.
    """
    # Create a new game instance
    game = CaroGame(size=15, first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    moves = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 4),  # X places at (7, 4)
        (7, 7),  # O places at (7, 7)
        (7, 3),  # X places at (7, 3)
        (7, 8),  # O places at (7, 8)
        (7, 2),  # X places at (7, 2)
        (7, 9),  # O places at (7, 9)
        (7, 1),  # X places at (7, 1)
    ]
    
    # Execute the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()