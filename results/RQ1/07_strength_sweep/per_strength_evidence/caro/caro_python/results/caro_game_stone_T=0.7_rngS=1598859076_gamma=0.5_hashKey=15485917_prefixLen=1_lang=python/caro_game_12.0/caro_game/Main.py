from caro import CaroGame, Player
from caro.types import.Status


def main():
    """Execute the canonical九-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    # Execute canonical九-move sequence
    move_sequence = [
        (7, 6),
        (7, 4),
        (7, 7),
        (7, 3),
        (7, 8),
        (7, 2),
        (7, 9),
        (7, 1),  # 第一次移动，X 在 (1,7) 位置
        (8, 0),  # 第二步，X 在 (1,8) 位置
        (8, 0),  # 第三步，X 在 (1,9) 位置
        (8, 0),  # 第一步，X 在 (1,1)，但会触发胜利条件
        (9, 0),  # 第二步，X 在 (1,2)
    ]
    

if __name__ == "__main__":
    main()