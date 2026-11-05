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
        self.max_score: int = 100
    
    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of a new game.
        
        Resets the score and game over status to initial values.
        """
        self.score = 0
        self.game_over = False
    
    def update_score(self) -> None:
        """
        Update the game score when a projectile hits a tank.
        
        Increases the score by 10 points. If the score reaches the maximum,
        the game ends.
        """
        self.score += 10
        if self.score >= self.max_score:
            self.game_over = True
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self.game_over
    
    def update(self) -> None:
        """
        Update the game state during each frame.
        
        This method can be extended to handle other state updates
        that occur regularly during gameplay.
        """
        # Placeholder for any additional state updates
        # Could include timer logic, level progression, etc.
        pass