"""Demonstration script for the Caro game.

Executes the canonical nine-move sequence to show a horizontal win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Create a new game with the default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the nine canonical moves
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()