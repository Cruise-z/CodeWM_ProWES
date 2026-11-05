"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
including score tracking and game over conditions.
"""

class State:
    """
    Manages the overall game state including score and game over conditions.
    
    This class encapsulates the state of the game such as the current score
    and whether the game has ended.
    """
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.game_over: bool = False
    
    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of a new game.
        
        Sets up the initial state of the game including resetting the score
        and marking the game as not over.
        """
        self.score = 0
        self.game_over = False
    
    def update_score(self) -> None:
        """
        Update the game score when a projectile hits a tank.
        
        Increases the score by 1 point each time a collision is detected.
        """
        self.score += 1
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self.game_over
    
    def set_game_over(self) -> None:
        """
        Set the game state to over.
        
        Marks the game as finished, which will stop the main game loop.
        """
        self.game_over = True
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self.score