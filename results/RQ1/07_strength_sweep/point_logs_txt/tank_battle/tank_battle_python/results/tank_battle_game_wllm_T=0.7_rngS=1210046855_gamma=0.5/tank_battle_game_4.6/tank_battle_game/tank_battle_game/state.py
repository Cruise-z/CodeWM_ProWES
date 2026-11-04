"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the game state including tanks, projectiles, and game progress."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        pass
    
    def update_tank_state(self, tank: Tank, direction: Tuple[float, float]) -> None:
        """Update the state of a tank by moving it.
        
        Args:
            tank (Tank): The tank to update.
            direction (Tuple[float, float]): Direction vector (dx, dy) to move the tank.
        """
        tank.move(direction)
    
    def update_projectile_state(self, projectile: Projectile) -> None:
        """Update the state of a projectile by moving it.
        
        Args:
            projectile (Projectile): The projectile to update.
        """
        projectile.move()
    
    def handle_projectile_tank_interaction(self, projectile: Projectile, 
                                         tank: Tank) -> bool:
        """Handle interaction between a projectile and a tank.
        
        Args:
            projectile (Projectile): The projectile involved in the interaction.
            tank (Tank): The tank involved in the interaction.
            
        Returns:
            bool: True if the interaction resulted in damage to the tank, False otherwise.
        """
        if projectile.is_active() and not tank.is_destroyed():
            return projectile.interact(tank)
        return False
    
    def check_game_over(self, tank1: Tank, tank2: Tank) -> bool:
        """Check if the game is over (i.e., one or both tanks are destroyed).
        
        Args:
            tank1 (Tank): First tank to check.
            tank2 (Tank): Second tank to check.
            
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return tank1.is_destroyed() or tank2.is_destroyed()
    
    def get_winner(self, tank1: Tank, tank2: Tank) -> Optional[str]:
        """Determine the winner of the game.
        
        Args:
            tank1 (Tank): First tank to check.
            tank2 (Tank): Second tank to check.
            
        Returns:
            Optional[str]: "Player 1" if tank1 wins, "Player 2" if tank2 wins,
            or None if the game is not yet over or tied.
        """
        if tank1.is_destroyed() and not tank2.is_destroyed():
            return "Player 2"
        elif tank2.is_destroyed() and not tank1.is_destroyed():
            return "Player 1"
        else:
            return None