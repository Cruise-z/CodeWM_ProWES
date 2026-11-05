"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame, Player
from caro.game import CaroGame as CaroGameImpl


def main() -> None:
    """Execute the canonical九-move horizontal X win demonstration.
    
    This function creates aCaroGame, makes exactly nine moves that result in
    player X Winning horizontally, thenprints the final game status.
    The sequence is deterministic and produces exactly one output line.
    """
    game = CaroGameImpl(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence
    sequence = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in sequence:
        game.move(row, col)
        
    # Print the final status
    status = game.status()
    print(f"Status: {status.name}")


if __name__ == "__main__":
    main()