"""Entry point for the Caro game demonstration.

This module constructs a CaroGame and executes the exact canonical
nine-move sequence to demonstrate a horizontal X win, then prints
the final game status and exits.
"""

from caro import CaroGame, Player


def main() -> None:
    """Run the canonical nine-move demonstration sequence."""
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence that leads to X win on ninth move
    canonical_moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Print the final status once and exit
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()