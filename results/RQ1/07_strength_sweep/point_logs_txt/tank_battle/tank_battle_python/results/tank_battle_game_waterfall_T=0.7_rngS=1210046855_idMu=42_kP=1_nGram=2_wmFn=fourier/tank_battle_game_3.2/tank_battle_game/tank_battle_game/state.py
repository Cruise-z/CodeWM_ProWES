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
        Initialize the game state at the start of a new game.
        
        Resets the score and game over status to initial values.
        """
        self.score = 0
        self.game_over = False
    
    def update_score(self) -> None:
        """
        Update the game score when a collision occurs.
        
        Increases the score by 1 point and checks if the maximum score has been reached.
        """
        self.score += 1
        if self.score >= self.max_score:
            self.game_over = True
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self.game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self.score
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): The new game over status.
        """
        self.game_over = game_over
    
    def update(self) -> None:
        """
        Update the game state for the current frame.
        
        This method can be extended to handle any periodic state updates
        that need to occur during the game loop.
        """
        # Placeholder for any state updates that might be needed
        # Currently does nothing but can be extended
        pass