"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class encapsulates the logic for updating and maintaining
    the overall game state including scores, round information, and game status.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state with default scores, round numbers,
        and game status indicators.
        """
        self._game_score: int = 0
        self._round_number: int = 1
        self._game_over: bool = False
        self._winner: str = ""
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method performs necessary state updates such as:
        - Updating scores
        - Checking win/lose conditions
        - Managing round transitions
        - Updating game status flags
        
        In a more complex implementation, this would integrate with
        collision detection results and other game systems.
        """
        # For now, we'll simulate basic state updates
        # In a real implementation, this would check:
        # - Collision results
        # - Projectile activity
        # - Tank health/status
        # - Round completion conditions
        
        # Example: Increment score when projectile is active
        # This is a simplified version for demonstration purposes
        if self._game_over:
            return
            
        # Simulate score increase (this would normally come from collision detection)
        self._game_score += 1
        
        # Example: Check for game over condition (simplified)
        if self._game_score >= 100:
            self._game_over = True
            self._winner = "Player"
            
        # Example: Progress to next round (simplified)
        if self._game_score >= 50:
            self._round_number += 1
            self._game_score = 0  # Reset score for new round
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state information.
        """
        return {
            "score": self._game_score,
            "round": self._round_number,
            "game_over": self._game_over,
            "winner": self._winner
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values,
        effectively preparing the game for a new session.
        """
        self._game_score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = ""