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
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions
    and snake-boundary/self-collision.
    """

    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], food_position: Tuple[int, int], 
                           segment_size: int) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            segment_size: The size of each grid segment in pixels
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check if snake head is at the same position as food
        return snake_head == food_position

    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int], boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with game boundaries.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            boundaries: The (width, height) of the game area
            
        Returns:
            True if collision occurred, False otherwise
        """
        head_x, head_y = snake_head
        width, height = boundaries
        
        # Check if head is outside the game boundaries
        return (head_x < 0 or head_x >= width or 
                head_y < 0 or head_y >= height)

    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Get the head position (first segment)
        head = snake_segments[0]
        
        # Check if head collides with any other segment (skip head comparison)
        for segment in snake_segments[1:]:
            if segment == head:
                return True
                
        return False