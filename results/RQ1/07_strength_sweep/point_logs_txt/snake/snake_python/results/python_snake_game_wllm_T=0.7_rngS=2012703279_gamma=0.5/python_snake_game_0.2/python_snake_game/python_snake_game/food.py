"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake game.
    
    The food is randomly positioned within the game area and
    can be consumed by the snake to grow longer.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._segment_size = segment_size
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten so it generates on first call

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            # Generate random position within grid
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Convert to pixel coordinates
            pixel_x = x * self._segment_size
            pixel_y = y * self._segment_size
            
            # Check if this position overlaps with snake
            if (pixel_x, pixel_y) not in snake_segments:
                self._position = (pixel_x, pixel_y)
                self._is_eaten = False
                break

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position

    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True

    def get_rect(self) -> pygame.Rect:
        """
        Get a pygame.Rect representing the food's bounding box.
        
        Returns:
            A pygame.Rect object representing the food's area
        """
        x, y = self._position
        return pygame.Rect(x, y, self._segment_size, self._segment_size)