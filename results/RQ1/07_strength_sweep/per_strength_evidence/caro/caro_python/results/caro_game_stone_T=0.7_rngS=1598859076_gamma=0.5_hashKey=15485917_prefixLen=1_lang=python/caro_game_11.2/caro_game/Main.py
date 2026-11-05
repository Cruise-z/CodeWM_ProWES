"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame,Player


def main() -> None:
    """Execute the canonical九-move sequence and printhefinal status."""
    game = CaroGame(size=15, first_player=Player.X)
    # Execute exactly nine moves as specified in thedesign
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    # Final print statement as required
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()