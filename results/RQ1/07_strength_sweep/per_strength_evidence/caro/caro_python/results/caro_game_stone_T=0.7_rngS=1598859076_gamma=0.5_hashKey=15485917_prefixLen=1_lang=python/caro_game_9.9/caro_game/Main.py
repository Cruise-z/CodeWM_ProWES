"""Runtime bootstrap that executes the canonical nine-movedemo and prints once."""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical九-move sequence and打印游戏结束状态"""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exactly nine moves to achieve horizontal X win
    canonical_sequence = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in canonical_sequence:
        game.move(row, col)
        
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()