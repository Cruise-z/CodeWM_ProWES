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
    Represents the food in the Snake game.
    
    The food is a single item that the snake can eat to grow longer.
    It generates new positions randomly within the game boundaries.
    """

    def __init__(self, segment_size: int = 20, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self._segment_size = segment_size
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position

    @property
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate a new position for the food that doesn't overlap with the snake.
        
        Args:
            snake_segments: A list of tuples representing the snake's segments
        """
        # Keep generating until we find a non-overlapping position
        while True:
            # Generate random position within screen bounds
            x = random.randint(0, (self._screen_width - self._segment_size) // self._segment_size) * self._segment_size
            y = random.randint(0, (self._screen_height - self._segment_size) // self._segment_size) * self._segment_size
            
            # Check if this position overlaps with any snake segment
            if (x, y) not in snake_segments:
                self._position = (x, y)
                self._is_eaten = False
                break

    def reset(self) -> None:
        """
        Reset the food state to indicate it has been eaten.
        """
        self._is_eaten = True