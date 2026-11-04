"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    The food is a single item that the snake can eat to grow.
    It is randomly positioned within the game boundaries.
    """

    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the food with grid settings and screen dimensions.
        
        Args:
            grid_size: The size of the grid cells (width and height)
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.grid_size = grid_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self._rect: pygame.Rect = pygame.Rect(0, 0, 0, 0)
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate new food at a random position within the screen bounds.
        
        The food position is snapped to the grid system to ensure it aligns
        with the snake's movement grid.
        """
        # Calculate maximum valid positions (accounting for grid size)
        max_x = (self.screen_width // self.grid_size) * self.grid_size - self.grid_size
        max_y = (self.screen_height // self.grid_size) * self.grid_size - self.grid_size
        
        # Generate random position within valid range
        x = random.randint(0, max_x // self.grid_size) * self.grid_size
        y = random.randint(0, max_y // self.grid_size) * self.grid_size
        
        self.position = (x, y)
        self._rect = pygame.Rect(x, y, self.grid_size, self.grid_size)

    def get_rect(self) -> pygame.Rect:
        """
        Get a pygame.Rect object representing the food's bounding box.
        
        Returns:
            pygame.Rect object representing the food's position and size
        """
        return self._rect.copy()