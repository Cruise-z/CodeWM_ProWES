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
    
    This class provides methods to check collisions between the snake's head
    and food, as well as collisions with boundaries and the snake's own body.
    """

    @staticmethod
    def check_snake_food_collision(snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if collision occurred, False otherwise
        """
        return snake_head == food_position

    @staticmethod
    def check_boundary_collision(head_position: Tuple[int, int], boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            boundaries: A tuple containing screen width and height
            
        Returns:
            True if collision occurred, False otherwise
        """
        screen_width, screen_height = boundaries
        head_x, head_y = head_position
        
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)

    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: A list of all snake segment positions
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Skip head comparison (first segment)
        head = snake_segments[0]
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False

    @staticmethod
    def check_collision(snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       boundaries: Tuple[int, int]) -> bool:
        """
        Comprehensive collision check.
        
        Checks for collisions with food, boundaries, and self.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            snake_segments: A list of all snake segment positions
            boundaries: A tuple containing screen width and height
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Check if snake ate food
        if Collision.check_snake_food_collision(snake_head, food_position):
            return False  # No collision, snake ate food
            
        # Check boundary collision
        if Collision.check_boundary_collision(snake_head, boundaries):
            return True
            
        # Check self collision
        if Collision.check_self_collision(snake_segments):
            return True
            
        return False