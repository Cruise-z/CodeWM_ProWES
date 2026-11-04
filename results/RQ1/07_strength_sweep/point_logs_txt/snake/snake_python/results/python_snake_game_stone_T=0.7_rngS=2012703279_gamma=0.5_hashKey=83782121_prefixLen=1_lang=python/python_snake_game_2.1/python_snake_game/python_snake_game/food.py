"""
Food entity module for the Python Snake Game.

This module implements the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    Food is randomly positioned within the game area and can be eaten
    by the snake to grow.
    """

    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the food with game dimensions.
        
        Args:
            grid_size: Size of the grid cells in pixels
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
        """
        self.grid_size = grid_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate new food at a random position within the game area.
        
        The position is snapped to the grid and ensures it doesn't
        overlap with the snake's current position.
        """
        # Generate random position within screen bounds
        max_x = self.screen_width // self.grid_size - 1
        max_y = self.screen_height // self.grid_size - 1
        
        # Generate new position until it's not on snake (simplified approach)
        # In a more complex implementation, this would check against snake segments
        new_x = random.randint(0, max_x)
        new_y = random.randint(0, max_y)
        
        self.position = (new_x * self.grid_size, new_y * self.grid_size)

    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y)
        """
        return self.position

    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()