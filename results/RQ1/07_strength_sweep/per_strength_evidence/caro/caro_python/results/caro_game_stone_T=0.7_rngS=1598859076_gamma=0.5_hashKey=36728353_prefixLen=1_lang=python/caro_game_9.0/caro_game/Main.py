"""Canonical demo entrypoint for Caro game.

Executes the exact nine-move sequence to trigger a horizontal X win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Create the game with the standard 15x15 board and X going first
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the precise nine moves to form a horizontal win for X
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5), (7, 6),
        (6, 6), (7, 7), (6, 7), (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the status once after the sequence completes
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()