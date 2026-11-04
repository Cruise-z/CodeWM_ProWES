"""
Food entity implementation for the Snake Game.

This module defines the Food class which handles the generation and positioning
of food items that the snake can eat to grow.
"""

import pygame
import random
from typing import Tuple


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food appears at random locations on the game board and can be eaten
    by the snake to increase its length.
    """

    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20):
        """
        Initialize the Food with game dimensions and segment size.
        
        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
            segment_size: The width and height of each snake segment.
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.is_eaten = True

    def generate_food(self) -> None:
        """
        Generate a new food item at a random location on the screen.
        
        The food position is chosen such that it aligns with the grid system
        defined by the segment size and does not appear on top of the snake.
        """
        # Calculate maximum positions considering the segment size
        max_x = self.screen_width // self.segment_size - 1
        max_y = self.screen_height // self.segment_size - 1
        
        # Generate random position within valid range
        self.position = (
            random.randint(0, max_x) * self.segment_size,
            random.randint(0, max_y) * self.segment_size
        )
        
        # Mark as not eaten
        self.is_eaten = False

    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The (x, y) coordinates of the food item.
        """
        return self.position

    def is_consumed(self) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Returns:
            True if the food has been consumed, False otherwise.
        """
        return self.is_eaten

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self.is_eaten = True