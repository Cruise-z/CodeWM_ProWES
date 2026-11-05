"""Entry point for the Caro game demonstrating the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X as the first player,
then performs the exactly nine canonical moves to result in an X win.
Afterwards, it prints the final game status and exits.
"""

from caro import CaroGame, Player, Status


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence and print final result."""
    # Create the game with default size (15) and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Define the nine canonical moves for a horizontal X win
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2)   # Player X - completes horizontal win
    ]
    
    # Execute the sequence of moves
    for row, col in moves:
        game.move(row, col)
    
    # Print the status once as required
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()