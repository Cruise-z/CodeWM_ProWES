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
    
    Food items are randomly generated within the game boundaries
    and can be eaten by the snake to grow longer.
    """
    
    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with game grid parameters.
        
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
        Generate a new food item at a random position within the game bounds.
        
        The food position is snapped to the nearest grid cell to ensure
        proper alignment with the game grid.
        """
        # Calculate maximum valid coordinates based on screen dimensions and grid size
        max_x = self.screen_width - self.grid_size
        max_y = self.screen_height - self.grid_size
        
        # Generate random coordinates within valid range
        rand_x = random.randint(0, max_x // self.grid_size) * self.grid_size
        rand_y = random.randint(0, max_y // self.grid_size) * self.grid_size
        
        # Set the food position
        self.position = (rand_x, rand_y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self.position