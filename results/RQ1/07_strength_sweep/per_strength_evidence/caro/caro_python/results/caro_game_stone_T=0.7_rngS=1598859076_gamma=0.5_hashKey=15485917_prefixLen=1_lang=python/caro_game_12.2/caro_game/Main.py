from caro import CaroGame, Player
from caro.types import.Status


def main():
    game = CaroGame(size=15, first_player=Player.X)
    # Execute exactly nine moves: horizontal X victory
    game.move(7, 3)  # Player X
    game.move(6, 3)  # Player O
    game.move(7, 4)  # Player X
    game.move(6, 4)  # Player O
    game.move(7, 5)  # Player X
    game.move(6, 5)  # Player O
    game.move(7, 6)  # Player X
    game.move(6, 6)  # Player O
    game.move(7, 7)  # Player X - wins!
    
    status = game.status()
    print(f"Status: {status.name}")


if __name__ == "__main__":
    main()