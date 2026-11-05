"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behaviors.
"""

from typing import Optional


class Tank:
    """
    Tank entity class representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up the initial position, direction, and other properties of the tank.
        """
        self._x_position: float = 0.0
        self._y_position: float = 0.0
        self._direction: float = 0.0  # Angle in degrees
        self._is_firing: bool = False
    
    def move(self) -> None:
        """
        Move the tank based on its current direction and speed.
        
        This method updates the tank's position according to its movement logic.
        In a more complex implementation, this might involve physics calculations
        or input handling from the user.
        """
        # Simple movement logic - move forward in current direction
        # For demonstration purposes, we'll just increment the x position
        self._x_position += 1.0
    
    def fire(self) -> Optional[str]:
        """
        Fire a projectile from the tank.
        
        This method initiates the firing action and returns a message indicating
        whether the shot was successful or if the tank is currently reloading.
        
        Returns:
            Optional[str]: A message describing the firing result or None if no firing occurred.
        """
        # For simplicity, assume the tank can always fire
        # In a real implementation, this might check ammo or cooldown status
        self._is_firing = True
        return "Tank fired a projectile"
    
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            tuple[float, float]: The (x, y) coordinates of the tank's position.
        """
        return (self._x_position, self._y_position)
    
    def get_direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            float: The direction angle in degrees.
        """
        return self._direction
    
    def set_position(self, x: float, y: float) -> None:
        """
        Set the tank's position to specified coordinates.
        
        Args:
            x (float): The new x-coordinate.
            y (float): The new y-coordinate.
        """
        self._x_position = x
        self._y_position = y
    
    def set_direction(self, direction: float) -> None:
        """
        Set the tank's direction to a specified angle.
        
        Args:
            direction (float): The new direction angle in degrees.
        """
        self._direction = direction