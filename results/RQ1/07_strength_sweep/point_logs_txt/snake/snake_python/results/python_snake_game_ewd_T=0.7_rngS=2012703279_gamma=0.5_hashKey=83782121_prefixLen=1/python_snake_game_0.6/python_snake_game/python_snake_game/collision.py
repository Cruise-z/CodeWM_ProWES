"""
Collision detection implementation for the Python Snake Game.

This module provides functionality to detect collisions between game entities
such as the snake and food, as well as boundaries and self-collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection logic for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including food consumption,
    boundary collisions, and self-collisions.
    """

    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int],
                           grid_size: int = 20) -> bool:
        """
        Check if the snake's head has collided with food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            grid_size: Size of each grid cell in pixels
            
        Returns:
            True if the snake head is over the food position, False otherwise
        """
        return snake_head == food_position

    @staticmethod
    def check_boundary_collision(position: Tuple[int, int], 
                               boundaries: Tuple[int, int]) -> bool:
        """
        Check if a position is outside the game boundaries.
        
        Args:
            position: Position to check (x, y)
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            True if position is outside boundaries, False otherwise
        """
        x, y = position
        width, height = boundaries
        
        return x < 0 or x >= width or y < 0 or y >= height

    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of all snake segment positions
            
        Returns:
            True if snake has collided with itself, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        # Skip the head segment when checking for self collision
        for segment in snake_segments[1:]:
            if segment == head:
                return True
                
        return False

    @staticmethod
    def check_collision(snake_head: Tuple[int, int],
                       food_position: Tuple[int, int],
                       boundaries: Tuple[int, int],
                       snake_segments: List[Tuple[int, int]],
                       grid_size: int = 20) -> bool:
        """
        Comprehensive collision check for the snake game.
        
        This method combines all collision checks: food, boundaries, and self-collision.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            boundaries: Game area dimensions as (width, height)
            snake_segments: List of all snake segment positions
            grid_size: Size of each grid cell in pixels
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Check food collision
        if Collision.check_food_collision(snake_head, food_position, grid_size):
            return True
            
        # Check boundary collision
        if Collision.check_boundary_collision(snake_head, boundaries):
            return True
            
        # Check self collision
        if Collision.check_self_collision(snake_segments):
            return True
            
        return False