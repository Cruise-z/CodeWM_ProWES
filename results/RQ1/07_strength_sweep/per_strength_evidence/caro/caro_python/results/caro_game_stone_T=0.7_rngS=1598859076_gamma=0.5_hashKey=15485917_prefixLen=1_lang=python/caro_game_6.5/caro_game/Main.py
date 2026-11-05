"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical nine-move sequence and print game status."""
    # Construct game with default size 15 and first player X
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exact canonical nine-move sequence
    # Horizontal win for X on the ninth move
    move_sequence = [
        (7, 3), (6, 3), (7, 4), (6, 4), (7, 5),
        (6, 5), (7, 6), (6, 6), (7, 7)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()