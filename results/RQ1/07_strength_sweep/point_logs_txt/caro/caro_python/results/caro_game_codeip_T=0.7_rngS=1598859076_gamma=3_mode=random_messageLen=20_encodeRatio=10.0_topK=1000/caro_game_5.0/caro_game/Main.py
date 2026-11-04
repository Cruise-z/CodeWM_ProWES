"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state."""
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # These coordinates represent a horizontal line of 5 stones starting at (7, 0)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X (winning move)
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    # Print final game status once
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()