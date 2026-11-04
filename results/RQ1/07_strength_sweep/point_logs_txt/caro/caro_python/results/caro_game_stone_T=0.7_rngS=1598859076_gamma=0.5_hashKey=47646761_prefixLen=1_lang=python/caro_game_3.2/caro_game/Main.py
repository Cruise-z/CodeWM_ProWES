"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move sequence and print the final result."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().name}")

if __name__ == "__main__":
    run_demo()