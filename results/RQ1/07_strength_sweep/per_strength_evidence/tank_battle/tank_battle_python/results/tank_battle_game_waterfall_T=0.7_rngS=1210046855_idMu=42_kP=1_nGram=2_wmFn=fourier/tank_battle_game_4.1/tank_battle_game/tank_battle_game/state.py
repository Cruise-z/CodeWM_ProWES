"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
including score tracking and game over conditions.
"""

class State:
    """
    Manages the overall game state including score and game over conditions.
    
    This class provides methods to initialize game state, update game state,
    and check if the game has ended.
    """
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.game_over: bool = False
    
    def initialize(self) -> None:
        """
        Initialize the game state.
        
        Sets up initial game state values such as score and game over status.
        """
        self.score = 0
        self.game_over = False
    
    def update_score(self) -> None:
        """
        Update the game score when a collision occurs.
        
        Increases the score by 1 point when a projectile hits a tank.
        """
        self.score += 1
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self.game_over
    
    def update(self) -> None:
        """
        Update the game state.
        
        This method is called each frame to update the game state.
        In a more complex implementation, this might handle time-based updates
        or other game state transitions.
        """
        # Placeholder for any state updates that might be needed
        # For now, we'll just ensure the game continues running
        pass