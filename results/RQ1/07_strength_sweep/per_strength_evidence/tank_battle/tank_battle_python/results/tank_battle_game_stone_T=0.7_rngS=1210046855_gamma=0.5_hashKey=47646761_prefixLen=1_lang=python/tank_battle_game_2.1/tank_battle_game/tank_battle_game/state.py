"""
Game state update module for the tank battle game.

This module implements the logic for updating the overall game state
based on the current situation of tanks, projectiles, and collisions.
"""

class State:
    """
    Game state manager for the tank battle game.
    
    This class encapsulates the logic for tracking and updating the
    overall game state including scores, round progress, and game outcomes.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including score tracking,
        round information, and game status flags.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = None
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method processes the current game situation and updates
        the state accordingly, including score changes, round progression,
        and game end conditions.
        """
        # In a more complex implementation, this would:
        # - Check for tank destruction
        # - Update scores based on hits
        # - Progress rounds
        # - Determine win/lose conditions
        
        # For now, we'll implement a simple state update
        # that demonstrates the interface
        
        # Example: increment score when a collision is detected
        # (In a real implementation, this would be triggered by collision detection)
        self._score += 10
        
        # Example: progress to next round every 100 points
        if self._score >= 100 * self._round_number:
            self._round_number += 1
        
        # Example: end game after 5 rounds
        if self._round_number > 5:
            self._game_over = True
            self._winner = "Player" if self._score > 500 else "Enemy"
    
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
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: The name of the winning player or "None" if no winner yet.
        """
        return self._winner if self._winner else "None"