"""Main entry point for the tank battle game."""

import sys
from tank_battle_game.game import Game


def main() -> str:
    """Main function to run the tank battle game.
    
    Returns:
        str: Status message indicating successful execution.
    """
    try:
        # Initialize the game
        game = Game()
        
        # Run the game
        game.run()
        
        return "Game executed successfully"
    except Exception as e:
        print(f"Error running game: {e}")
        return f"Game failed with error: {e}"


if __name__ == "__main__":
    result = main()
    sys.exit(0 if result.startswith("Game executed successfully") else 1)