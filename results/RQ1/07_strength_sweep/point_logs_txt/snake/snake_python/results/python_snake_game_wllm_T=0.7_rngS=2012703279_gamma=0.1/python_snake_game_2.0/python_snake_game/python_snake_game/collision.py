"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    Provides methods to check collisions between the snake's head and food,
    as well as collisions with game boundaries and the snake's own body.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake/food segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int], 
                       snake_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with food, boundaries, or itself.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            snake_positions: List of all current snake segment positions
            
        Returns:
            True if a collision occurred, False otherwise
        """
        # Check if snake head collides with food
        if snake_head == food_position:
            return True
        
        # Check if snake head collides with boundaries
        if (snake_head[0] < 0 or snake_head[0] >= self.screen_width or
            snake_head[1] < 0 or snake_head[1] >= self.screen_height):
            return True
        
        # Check if snake head collides with itself
        if snake_head in snake_positions[1:]:  # Skip head comparison with itself
            return True
        
        return False