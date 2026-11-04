"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
based on events like collisions and game progress.
"""

from typing import Optional, Tuple


class State:
    """
    Game state class that manages the overall game progress and conditions.
    
    This class handles tracking game status, determining game over conditions,
    and updating the state based on game events.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial game state including score, game status, and other relevant information.
        """
        self._score: int = 0
        self._game_over: bool = False
        self._round_number: int = 1
    
    def update(self, collision_result: Optional[Tuple[bool, str]]) -> None:
        """
        Update the game state based on the latest event.
        
        This method processes collision results and updates the game state accordingly.
        It may increase score, change round, or end the game based on the event.
        
        Args:
            collision_result: Optional tuple containing collision information
                             (collision_occurred: bool, collision_type: str)
        """
        # Process collision result if available
        if collision_result is not None:
            collision_occurred, collision_type = collision_result
            
            # Update score based on collision type
            if collision_occurred:
                if collision_type == "tank_projectile":
                    self._score += 10
                elif collision_type == "projectile_wall":
                    self._score += 5
        
        # Update round number (in a real implementation, this might depend on game progress)
        self._round_number += 1
    
    def is_game_over(self) -> bool:
        """
        Check if the game has reached its end conditions.
        
        This method evaluates whether the game should terminate based on current state.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        # Game ends when round reaches a certain number or other conditions are met
        # For demonstration purposes, we'll consider game over at round 10
        return self._round_number >= 10
    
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