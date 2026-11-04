"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

class State:
    """Manages the overall game state including score and game over conditions."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.game_over: bool = False
        
    def initialize(self) -> None:
        """
        Initialize the game state at the start of a new game.
        
        Sets up initial game state values.
        """
        self.score = 0
        self.game_over = False
        
    def update_score(self) -> None:
        """
        Update the game score when a collision occurs.
        
        Increases the score by 1 point.
        """
        self.score += 1
        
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
        
        This method can be extended to include additional state updates
        such as checking win conditions, updating timers, etc.
        """
        # For now, just check if we should end the game based on score
        # In a more complex implementation, this might check for win/lose conditions
        if self.score >= 10:  # Example win condition
            self.game_over = True