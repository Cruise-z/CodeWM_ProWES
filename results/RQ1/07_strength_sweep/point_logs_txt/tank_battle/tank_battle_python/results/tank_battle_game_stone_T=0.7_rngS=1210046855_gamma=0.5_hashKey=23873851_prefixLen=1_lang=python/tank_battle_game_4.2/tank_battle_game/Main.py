"""Main entry point for the tank battle game."""

import sys
from tank_battle_game.game import Game


def main() -> int:
    """Main function to run the tank battle game.
    
    Returns:
        int: Exit code (0 for success, non-zero for failure).
    """
    try:
        # Initialize and run the game
        game = Game()
        game.run()
        return 0
    except Exception as e:
        print(f"Error running game: {e}", file=sys.stderr)
        return 1


if __name__ == "__main__":
    sys.exit(main())