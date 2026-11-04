"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state based on events.
"""

class State:
    """Handles updating the game state based on events like collisions."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._score: int = 0
        self._game_over: bool = False
    
    def update(self) -> None:
        """
        Update the game state.
        
        This method is called when significant events occur, such as collisions,
        and updates the internal state accordingly.
        """
        # Increment score when a collision occurs
        self._score += 1
        
        # In a more complex implementation, this might check win/lose conditions
        # and set game_over flag accordingly
        if self._score >= 10:  # Example win condition
            self._game_over = True
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over