"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any, Optional


class State:
    """Handles game state management and updates."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self.game_running = True
        self.score = 0
        self.round_number = 1
        self.player_lives = 3
        self.game_over = False
        self.winner = None
    
    def update(self, 
               collision_detected: bool = False,
               projectile_fired: bool = False,
               tank_destroyed: bool = False) -> None:
        """
        Update the game state based on game events.
        
        Args:
            collision_detected: Whether a collision was detected
            projectile_fired: Whether a projectile was fired
            tank_destroyed: Whether a tank was destroyed
        """
        # Update score when collision occurs
        if collision_detected:
            self.score += 10
        
        # Update round number
        if projectile_fired:
            self.round_number += 1
        
        # Handle tank destruction
        if tank_destroyed:
            self.player_lives -= 1
            if self.player_lives <= 0:
                self.game_over = True
                self.winner = "Enemy"
        
        # Check win condition (simplified)
        if self.score >= 100:
            self.game_over = True
            self.winner = "Player"
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state information
        """
        return {
            "game_running": self.game_running,
            "score": self.score,
            "round_number": self.round_number,
            "player_lives": self.player_lives,
            "game_over": self.game_over,
            "winner": self.winner
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self.__init__()
    
    def set_game_running(self, running: bool) -> None:
        """
        Set whether the game is currently running.
        
        Args:
            running: Boolean indicating if game should be running
        """
        self.game_running = running
    
    def add_score(self, points: int) -> None:
        """
        Add points to the player's score.
        
        Args:
            points: Number of points to add
        """
        self.score += points
    
    def take_damage(self) -> None:
        """
        Reduce player lives when taking damage.
        """
        self.player_lives -= 1
        if self.player_lives <= 0:
            self.game_over = True
            self.winner = "Enemy"
    
    def check_win_condition(self) -> bool:
        """
        Check if the win condition has been met.
        
        Returns:
            True if win condition is met, False otherwise
        """
        return self.score >= 100
    
    def check_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self.game_over
    
    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            Name of the winner or None if no winner yet
        """
        return self.winner