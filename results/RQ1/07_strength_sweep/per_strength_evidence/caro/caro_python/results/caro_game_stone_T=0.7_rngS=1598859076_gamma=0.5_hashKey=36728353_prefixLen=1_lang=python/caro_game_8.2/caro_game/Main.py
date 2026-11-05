"""Demonstration of the Caro game with the canonical nine-move winning sequence."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the fixed nine-move sequence leading to horizontal X win
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final state
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()