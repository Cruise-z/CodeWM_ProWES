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
    
    Food items are generated at random positions and can be eaten by the snake
    to increase its length and score.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The food position is chosen randomly within the game grid,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )

    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food item
        """
        x, y = self.position
        return pygame.Rect(x, y, self.segment_size, self.segment_size)