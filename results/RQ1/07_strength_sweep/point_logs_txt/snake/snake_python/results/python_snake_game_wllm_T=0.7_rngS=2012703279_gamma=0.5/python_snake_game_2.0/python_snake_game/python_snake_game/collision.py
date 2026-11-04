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
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collision, and food collisions.
    """
    
    @staticmethod
    def check_wall_collision(position: Tuple[int, int], 
                           grid_size: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with the game boundaries.
        
        Args:
            position: Tuple (x, y) representing the position to check.
            grid_size: Tuple (width, height) representing the game grid dimensions.
            
        Returns:
            True if the position is outside the grid boundaries, False otherwise.
        """
        x, y = position
        width, height = grid_size
        
        return x < 0 or x >= width or y < 0 or y >= height
    
    @staticmethod
    def check_snake_collision(snake_segments: List[Tuple[int, int]], 
                            position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments.
            position: Tuple (x, y) to check for collision.
            
        Returns:
            True if the position collides with the snake, False otherwise.
        """
        return position in snake_segments
    
    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments.
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        return Collision.check_snake_collision(snake_segments[1:], head)
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: Tuple (x, y) representing the snake's head position.
            food_position: Tuple (x, y) representing the food position.
            
        Returns:
            True if the snake head and food position match, False otherwise.
        """
        return snake_head == food_position