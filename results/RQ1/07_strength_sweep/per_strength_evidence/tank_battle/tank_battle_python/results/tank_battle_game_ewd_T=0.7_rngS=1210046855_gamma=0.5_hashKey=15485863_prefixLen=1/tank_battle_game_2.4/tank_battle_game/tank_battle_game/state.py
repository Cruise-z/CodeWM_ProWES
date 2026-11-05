"""
Game state update module for the tank battle game.

This module implements the game state management logic
as part of the game's pure rules.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up default game state parameters.
        """
        self.game_over = False
        self.score = 0
        self.round_number = 1
        self.player_lives = 3
        self.enemy_count = 5
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method handles the logic for updating various game state
        variables such as score, lives, and round progression.
        """
        # Example state update logic
        # In a real implementation, this would check for game over conditions,
        # update scores based on hits, manage player/enemy lives, etc.
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state information
        """
        return {
            "game_over": self.game_over,
            "score": self.score,
            "round_number": self.round_number,
            "player_lives": self.player_lives,
            "enemy_count": self.enemy_count
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values,
        effectively starting a new game.
        """
        self.game_over = False
        self.score = 0
        self.round_number = 1
        self.player_lives = 3
        self.enemy_count = 5
    
    def increment_score(self, points: int) -> None:
        """
        Increment the player's score.
        
        Args:
            points: Number of points to add to the score
        """
        self.score += points
    
    def decrement_lives(self) -> None:
        """
        Decrement the player's remaining lives.
        """
        self.player_lives -= 1
        if self.player_lives <= 0:
            self.game_over = True
    
    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self.round_number += 1
        self.enemy_count += 2  # Increase enemies each round