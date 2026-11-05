"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for various types of collisions
    such as snake-food collision and snake-self collision.
    """

    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int],
                           segment_size: int) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The (x, y) position of the snake's head
            food_position: The (x, y) position of the food
            segment_size: The width and height of each segment
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        head_x, head_y = snake_head
        food_x, food_y = food_position
        
        # Check if the snake head overlaps with the food
        return (head_x == food_x and head_y == food_y)

    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False

    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int],
                               bounds: Tuple[int, int],
                               segment_size: int) -> bool:
        """
        Check if the snake head has collided with the game boundaries.
        
        Args:
            snake_head: The (x, y) position of the snake's head
            bounds: The (width, height) of the game area
            segment_size: The width and height of each segment
            
        Returns:
            True if the snake head collides with the boundaries, False otherwise
        """
        head_x, head_y = snake_head
        width, height = bounds
        
        # Check if head is outside the boundaries
        return (head_x < 0 or head_x >= width or 
                head_y < 0 or head_y >= height)