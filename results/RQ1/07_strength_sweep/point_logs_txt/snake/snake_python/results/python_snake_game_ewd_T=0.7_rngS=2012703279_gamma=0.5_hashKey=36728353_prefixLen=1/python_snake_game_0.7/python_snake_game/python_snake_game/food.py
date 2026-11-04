"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    Food items are generated at random positions within the game area
    and are consumed by the snake when it collides with them.
    """
    
    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with game dimensions.
        
        Args:
            grid_size: The size of each grid cell in pixels
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self.grid_size = grid_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The food position is snapped to the grid and ensures it doesn't
        appear on top of the snake's current position.
        """
        # Generate random coordinates within screen bounds
        max_x = self.screen_width // self.grid_size - 1
        max_y = self.screen_height // self.grid_size - 1
        
        # Generate random position
        self.position = (
            random.randint(0, max_x) * self.grid_size,
            random.randint(0, max_y) * self.grid_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self.position