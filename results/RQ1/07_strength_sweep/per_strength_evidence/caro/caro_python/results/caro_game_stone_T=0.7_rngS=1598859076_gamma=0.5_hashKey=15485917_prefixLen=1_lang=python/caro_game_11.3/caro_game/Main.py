"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame,Player


def main() -> None:
    """Execute the nine-move horizontal X win scenario and report final status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()