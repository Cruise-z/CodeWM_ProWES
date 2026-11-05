"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame, Player

def main():
    """Execute the canonical九-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Exact nine-move horizontal sequence to achieve X win
    sequence = [
        (7, 6), (8, 6), (7, 7), (8, 7), 
        (7, 8), (8, 8), (7, 9), (8, 9), 
        (7, 10)
    ]
    
    for row, col in sequence:
        game.move(row, col)
        
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    main()