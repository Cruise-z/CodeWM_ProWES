from caro import CaroGame, Player
from caro.types import.Status


def main():
    """Execute the canonical九-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence
    move_sequence = [
        (7, 6),
        (7, 7),
        (7, 4),
        (7, 8), 
        (7, 3),
        (7, 9),  # Winning move for player X
        (8, 6),
        (9, 6),
        (10, 6)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    status = game.status()    
    print(f"Status: {status.name}")


if __name__ == "__main__":
    main()