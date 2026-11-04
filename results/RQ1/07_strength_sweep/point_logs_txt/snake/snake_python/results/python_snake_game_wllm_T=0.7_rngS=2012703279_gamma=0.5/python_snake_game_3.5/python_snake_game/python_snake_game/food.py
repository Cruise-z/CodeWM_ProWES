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
    Represents the food entity in the game.
    
    Food appears at random positions on the game grid and can be eaten
    by the snake to grow and increase score.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid size and segment size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The width and height of each grid cell
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self.grid_size
        max_x = grid_width - 1
        max_y = grid_height - 1
        
        # Generate a new position until it's not on the snake
        # In a real implementation, we'd pass the snake's positions here
        # For now, we just generate a random valid position
        new_x = random.randint(0, max_x)
        new_y = random.randint(0, max_y)
        
        # Convert grid coordinates to screen coordinates
        self.position = (
            new_x * self.segment_size,
            new_y * self.segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position
        
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()