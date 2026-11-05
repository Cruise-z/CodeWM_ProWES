"""
Food entity module for the Python Snake Game.

This module implements the Food class which handles food generation
and position management for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid and
    can be eaten by the snake to grow.
    """

    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the food with grid parameters.
        
        Args:
            grid_size: The size of each grid cell in pixels
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self.grid_size = grid_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen such that it falls within the screen boundaries
        and aligns with the grid structure.
        """
        # Calculate maximum valid coordinates based on grid size and screen dimensions
        max_x = (self.screen_width // self.grid_size) - 1
        max_y = (self.screen_height // self.grid_size) - 1
        
        # Generate random position within valid range
        self.position = (
            random.randint(0, max_x) * self.grid_size,
            random.randint(0, max_y) * self.grid_size
        )
    
    def generate_food(self) -> Tuple[int, int]:
        """
        Generate new food at a random position.
        
        Returns:
            The position of the newly generated food as (x, y)
        """
        self._generate_food()
        return self.position
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The position of the food as (x, y)
        """
        return self.position