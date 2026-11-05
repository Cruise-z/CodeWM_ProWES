"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation and
positioning of food items that the snake can eat to grow.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    Food items appear randomly on the game board and can be eaten by the snake
    to increase its length and score.
    """

    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generated = False

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position

    def generate_food(self, boundaries: Tuple[int, int], 
                     snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with snake.
        
        Args:
            boundaries: The (width, height) of the game area
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            # Generate random position within boundaries
            max_x = boundaries[0] // self._segment_size - 1
            max_y = boundaries[1] // self._segment_size - 1
            
            x = random.randint(0, max_x)
            y = random.randint(0, max_y)
            
            new_position = (x * self._segment_size, y * self._segment_size)
            
            # Check if this position overlaps with any snake segment
            if new_position not in snake_segments:
                self._position = new_position
                self._generated = True
                break

    def is_generated(self) -> bool:
        """
        Check if food has been generated.
        
        Returns:
            True if food has been generated, False otherwise
        """
        return self._generated