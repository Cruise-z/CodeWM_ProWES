"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Python Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions,
    snake-boundary collisions, and snake-self collisions.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the collision detector with screen dimensions.
        
        Args:
            screen_size: Tuple of (width, height) representing the game window size
        """
        self._screen_size = screen_size

    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: Tuple of (x, y) coordinates for the snake's head
            food_position: Tuple of (x, y) coordinates for the food
            
        Returns:
            True if the snake head overlaps with the food position, False otherwise
        """
        return snake_head == food_position

    def check_boundary_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position is outside the game boundaries.
        
        Args:
            position: Tuple of (x, y) coordinates to check
            
        Returns:
            True if the position is outside the screen boundaries, False otherwise
        """
        x, y = position
        screen_width, screen_height = self._screen_size
        
        return (x < 0 or x >= screen_width or y < 0 or y >= screen_height)

    def check_self_collision(self, snake_segments: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments
            
        Returns:
            True if the snake's head collides with any of its segments, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any segment except the head itself
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False