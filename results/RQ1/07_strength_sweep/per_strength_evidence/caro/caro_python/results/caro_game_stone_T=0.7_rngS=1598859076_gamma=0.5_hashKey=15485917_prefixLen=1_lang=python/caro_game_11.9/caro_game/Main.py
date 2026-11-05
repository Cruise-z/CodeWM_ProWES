from caro import CaroGame, Player

def main():
    """Execute the canonical九-move sequence and打印游戏结束状态"""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exactly nine moves forming a horizontal winningline for X
    canonical_sequence = [
        (7, 6), (8, 6), (7, 7), (8, 7),
        (7, 8), (8, 8), (7, 9), (8, 9), (7, 10)
    ]
    
    for row, col in canonical_sequence:
        game.move(row, col)
        
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    main()