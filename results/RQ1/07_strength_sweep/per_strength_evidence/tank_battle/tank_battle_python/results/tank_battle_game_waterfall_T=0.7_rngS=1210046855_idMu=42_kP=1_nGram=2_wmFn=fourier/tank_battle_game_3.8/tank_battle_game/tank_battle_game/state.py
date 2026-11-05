"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
including score tracking and game over conditions.
"""

class State:
    """
    Manages the overall game state including score and game over conditions.
    
    This class encapsulates the game's state information and provides methods
    to update and check the state during gameplay.
    """
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.game_over: bool = False
    
    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of a new game.
        
        Sets up initial state values like score and game over flag.
        """
        self.score = 0
        self.game_over = False
    
    def update_score(self) -> None:
        """
        Update the game score when a projectile hits a target.
        
        Increases the score by 1 point each time a successful hit occurs.
        """
        self.score += 1
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        # For this simple implementation, game never ends
        # In a more complex game, this might check for player lives or other conditions
        return self.game_over
    
    def update(self) -> None:
        """
        Update the game state during each frame of the game loop.
        
        This method can be extended to include any state updates that need
        to happen every frame.
        """
        # Placeholder for any future state updates
        pass