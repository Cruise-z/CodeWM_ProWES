"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame, Player
from caro.game import CaroGame

def main():
    """Execute the canonical九-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    # Execute canonical九-move sequence
    move_sequence = [
        (7, 6),  # Player X
        (7, 7),  # Player O  
        (7, 4),  # Player X
        (7, 8),  # Player O
        (7, 3),  # Player X
        (7, 9),  # Player O
        (7, 2),  # Player X
        (7, 10), # Player O
        (7, 1),  # Player X - Should win here
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
        # Check if game ends after this move
        status = game.status()  
        if status != game.status():
            break
        
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    main()