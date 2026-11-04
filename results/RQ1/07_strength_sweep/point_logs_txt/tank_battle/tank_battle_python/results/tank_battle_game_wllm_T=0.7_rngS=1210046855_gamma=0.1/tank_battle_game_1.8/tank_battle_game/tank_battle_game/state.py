"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state including scores, rounds, and game progress.
"""

class State:
    """Manages the overall game state and updates it according to game rules."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state values including score, round number,
        and game status.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically check for win/lose conditions,
        update scores, advance rounds, or modify game parameters
        based on recent events like collisions.
        """
        # In a real implementation, this would:
        # - Check if game is over
        # - Update scores based on recent events
        # - Advance rounds if needed
        # - Modify game parameters
        
        # Placeholder implementation
        if self._score >= 100:
            self._game_over = True
        
        # Increment round if game is not over
        if not self._game_over:
            self._round_number += 1
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score (int): The new score to set.
        """
        self._score = score
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): True to mark game as over, False otherwise.
        """
        self._game_over = game_over