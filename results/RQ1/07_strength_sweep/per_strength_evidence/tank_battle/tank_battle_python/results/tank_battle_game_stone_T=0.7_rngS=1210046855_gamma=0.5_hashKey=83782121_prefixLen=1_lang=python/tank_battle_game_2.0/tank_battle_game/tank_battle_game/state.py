"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
including initialization, tracking game progress, and finalization.
"""

class State:
    """Manages the overall game state including initialization, progression, and termination."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_over: bool = False
        self._score: int = 0
        
    def initialize(self) -> None:
        """Initialize the game state at the beginning of a game session.
        
        This method sets up the initial state of the game including resetting
        scores and game over status.
        """
        self._game_over = False
        self._score = 0
        
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
        
    def update(self) -> None:
        """Update the game state based on events.
        
        This method would typically increment score or update game statistics
        when certain events occur like projectile interactions.
        """
        self._score += 10  # Example scoring system
        
    def finalize(self) -> None:
        """Finalize the game state when the game ends.
        
        This method performs cleanup operations and prepares the final game state.
        """
        self._game_over = True
        print(f"Game finalized. Final score: {self._score}")
        
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
        
    def set_score(self, score: int) -> None:
        """Set the game score.
        
        Args:
            score (int): The new score to set.
        """
        self._score = score