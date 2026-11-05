"""Demonstration of the Caro game using the canonical nine-move sequence.

Executes a predetermined series of moves to trigger a horizontal win
for Player X, printing the final game status once.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Create the game with a 15x15 board, starting with Player X
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the nine canonical moves
    moves = [
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2)   # Player X - completes horizontal win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the status once
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()