"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    such as snake-food, snake-boundary, and snake-self collisions.
    """

    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int],
                           segment_size: int) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The (x, y) position of the snake's head
            food_position: The (x, y) position of the food
            segment_size: The width and height of each segment
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        head_x, head_y = snake_head
        food_x, food_y = food_position
        
        # Check if head position matches food position
        return (head_x == food_x and head_y == food_y)

    @staticmethod
    def check_boundary_collision(position: Tuple[int, int], 
                               bounds: Tuple[int, int],
                               segment_size: int) -> bool:
        """
        Check if a position is outside the game boundaries.
        
        Args:
            position: The (x, y) position to check
            bounds: The (width, height) of the game area
            segment_size: The width and height of each segment
            
        Returns:
            True if the position is outside the boundaries, False otherwise
        """
        x, y = position
        width, height = bounds
        
        # Check if position is outside the game area
        return (x < 0 or x >= width or y < 0 or y >= height)

    @staticmethod
    def check_self_collision(snake_segments: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of tuples representing snake segments
            
        Returns:
            True if the snake's head collides with any part of its body, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment except the last one
        # (which is the segment that was just moved away from)
        return head in snake_segments[1:]