"""Demonstration of the Caro game with the canonical nine-move winning sequence."""

from caro import CaroGame, Player
from caro.errors import GameOverError

def run_demo() -> None:
    """Execute the canonical nine-move demo that leads to an X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine canonical moves
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 6), (5, 6), (4, 6), (7, 10)
    ]
    
    for row, col in moves:
        try:
            game.move(row, col)
        except GameOverError:
            # Game should not be over until the ninth move
            raise RuntimeError(f"Expected GameOverError on move {row},{col}")
    
    print(f"Status: {game.status().value}")
    
if __name__ == "__main__":
    run_demo()