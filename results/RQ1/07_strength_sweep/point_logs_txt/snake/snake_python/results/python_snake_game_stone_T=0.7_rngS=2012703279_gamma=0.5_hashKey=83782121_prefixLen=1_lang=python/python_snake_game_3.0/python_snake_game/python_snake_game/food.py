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
    
    The food is a single segment that appears at random positions
    on the game grid. The snake can eat the food to grow.
    """

    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the food with grid settings and screen dimensions.
        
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
        Generate a new food position at a random location on the grid.
        
        The position is chosen such that it falls within the screen boundaries
        and aligns with the grid size.
        """
        # Calculate maximum valid coordinates based on grid size and screen dimensions
        max_x = (self.screen_width // self.grid_size) * self.grid_size - self.grid_size
        max_y = (self.screen_height // self.grid_size) * self.grid_size - self.grid_size
        
        # Generate random position that aligns with grid
        self.position = (
            random.randint(0, max_x // self.grid_size) * self.grid_size,
            random.randint(0, max_y // self.grid_size) * self.grid_size
        )
        
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return pygame.Rect(self.position[0], self.position[1], 
                          self.grid_size, self.grid_size)
        
    def refresh(self) -> None:
        """
        Refresh the food position by generating a new random position.
        """
        self._generate_food()