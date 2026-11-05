"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame, Player

def main():
    """Execute the canonical九-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Exact nine-move horizontal winning sequence
    sequence = [
        (7, 3),  # Player X
        (7, 4),  # Player O  
        (7, 0),  # Player X
        (7, 5),  # Player O
        (7, 1),  # Player X
        (7, 6),  # Player O
        (7, 2),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X - wins!
    ]
    
    for row, col in sequence:
        game.move(row, col)
        
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    main()