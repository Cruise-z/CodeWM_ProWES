"""Demonstration of the Caro game using the canonical nine-move sequence.

Executes a predetermined series of moves to trigger a horizontal win
for Player X, printing the final game status once.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo and print final result."""
    # Create a game with the default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)
    
    # Execute the precise nine-move sequence to get an X win
    moves = [
        (7, 5), (6, 5), (7, 6),
        (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()