"""Main entry point for the tank battle game."""

import sys
from tank_battle_game.game import Game


def main() -> str:
    """Run the tank battle game.
    
    Returns:
        str: Game result message.
    """
    try:
        game = Game()
        return game.run()
    except Exception as e:
        print(f"Game error: {e}")
        return "error"


if __name__ == "__main__":
    result = main()
    sys.exit(0 if result == "success" else 1)