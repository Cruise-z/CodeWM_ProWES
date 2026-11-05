"""
Game state update module for the tank battle game.

This module implements the logic for updating the overall game state
based on the current situation of game entities.
"""

class State:
    """
    Game state management system for the tank battle game.
    
    This class handles the updating and maintenance of the game's
    overall state, including scores, round status, and game progression.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including score, round number,
        and game status indicators.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = None
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs the necessary updates to the game state
        such as incrementing scores, checking win/lose conditions,
        and managing round transitions.
        """
        # In a more complex implementation, this would:
        # - Check for winning conditions
        # - Update scores based on actions
        # - Manage round progression
        # - Handle game over scenarios
        
        # Placeholder for state update logic
        # For now, we'll just increment the round number
        self._round_number += 1
        
        # Simple game over condition (example)
        if self._round_number > 10:
            self._game_over = True
            self._winner = "Player"
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: The name of the winner, or None if no winner yet.
        """
        return self._winner