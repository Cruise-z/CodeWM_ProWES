"""Demonstration of the Caro game with the canonical nine-move winning sequence."""

from caro import CaroGame, Player
from caro.errors import GameOverError

def run_demo() -> None:
    """Execute the canonical nine-move demo that leads to an X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the nine canonical moves
    moves = [
        (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 5), (7, 4),
        (7, 3), (7, 2), (7, 1)
    ]
    
    for row, col in moves:
        try:
            game.move(row, col)
        except GameOverError:
            # Game shouldn't end early during the demo
            raise RuntimeError("Game ended prematurely")
        
    print(f"Status: {game.status().value}")
    
if __name__ == "__main__":
    run_demo()