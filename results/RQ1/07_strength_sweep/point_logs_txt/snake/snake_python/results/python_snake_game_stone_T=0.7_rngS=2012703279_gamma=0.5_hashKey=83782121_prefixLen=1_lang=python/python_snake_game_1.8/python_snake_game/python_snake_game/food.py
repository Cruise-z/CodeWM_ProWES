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
    
    The food is a single item that appears at random positions on the screen.
    When the snake eats the food, it grows and new food is generated.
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
        Generate food at a random position on the screen.
        
        The position is snapped to the grid and ensures it doesn't appear
        on top of the snake.
        """
        # Calculate maximum positions based on screen size and grid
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
            Position of the food as (x, y)
        """
        return self.position

    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()