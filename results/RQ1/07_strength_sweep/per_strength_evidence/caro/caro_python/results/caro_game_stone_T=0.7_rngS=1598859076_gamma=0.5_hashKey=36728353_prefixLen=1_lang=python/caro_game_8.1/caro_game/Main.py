"""Demonstration of the Caro game with the canonical nine-move winning sequence."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo and print final result."""
    # Construct game with default size (15) and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the fixed nine-move sequence to get a horizontal win for X
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),  # First five X moves
        (7, 4), (7, 3), (7, 2), (7, 1)           # Next four O moves
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()