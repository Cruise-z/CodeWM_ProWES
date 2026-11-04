"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

class Tank:
    """
    Represents a tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """

    def __init__(self) -> None:
        """
        Initialize the tank with default properties.
        """
        self._position_x = 0.0
        self._position_y = 0.0
        self._direction = 0.0

    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its current direction.
        """
        # In a real implementation, this would calculate new position based on direction and speed
        # For now, we'll just simulate movement
        self._position_x += 1.0
        self._position_y += 1.0

    def fire(self) -> None:
        """
        Fire a projectile from the tank.
        
        This method would typically create and launch a projectile object.
        """
        # In a real implementation, this would create a projectile at the tank's position
        # and set its initial trajectory based on the tank's direction
        pass

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            tuple[float, float]: The x and y coordinates of the tank's position.
        """
        return (self._position_x, self._position_y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the tank.
        
        Args:
            x (float): The new x coordinate.
            y (float): The new y coordinate.
        """
        self._position_x = x
        self._position_y = y

    def get_direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            float: The direction in degrees.
        """
        return self._direction

    def set_direction(self, direction: float) -> None:
        """
        Set the direction of the tank.
        
        Args:
            direction (float): The new direction in degrees.
        """
        self._direction = direction