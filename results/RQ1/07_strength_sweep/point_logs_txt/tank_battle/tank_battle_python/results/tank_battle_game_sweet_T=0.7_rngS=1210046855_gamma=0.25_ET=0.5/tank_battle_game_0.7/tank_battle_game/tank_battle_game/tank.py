"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Optional


class Tank:
    """
    Tank domain entity representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0) -> None:
        """
        Initialize the tank with optional starting position.
        
        Args:
            x (float): Initial x-coordinate of the tank. Defaults to 0.0.
            y (float): Initial y-coordinate of the tank. Defaults to 0.0.
        """
        self._x = x
        self._y = y
        self._health: int = 100
    
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the tank by the specified delta coordinates.
        
        Args:
            dx (float): Change in x-coordinate. Defaults to 0.0.
            dy (float): Change in y-coordinate. Defaults to 0.0.
        """
        self._x += dx
        self._y += dy
    
    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[bool]: True if firing was successful, None otherwise.
        """
        # In a more complex implementation, this might return a Projectile object
        # For now, we'll just indicate that firing occurred
        return True
    
    @property
    def x(self) -> float:
        """Get the current x-coordinate of the tank."""
        return self._x
    
    @property
    def y(self) -> float:
        """Get the current y-coordinate of the tank."""
        return self._y
    
    @property
    def health(self) -> int:
        """Get the current health of the tank."""
        return self._health
    
    @health.setter
    def health(self, value: int) -> None:
        """Set the health of the tank."""
        self._health = value