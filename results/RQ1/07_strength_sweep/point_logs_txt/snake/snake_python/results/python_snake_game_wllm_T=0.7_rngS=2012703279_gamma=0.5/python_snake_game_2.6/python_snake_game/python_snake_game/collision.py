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
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    @staticmethod
    def check_collision(snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int], 
                       boundaries: Tuple[int, int]) -> dict:
        """
        Check for various types of collisions in the game.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            food_position: Position of the food (x, y)
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            Dictionary containing collision status for different scenarios:
            - boundary_collision: bool
            - self_collision: bool
            - food_collision: bool
        """
        # Check boundary collision
        width, height = boundaries
        head_x, head_y = snake_head
        
        boundary_collision = (
            head_x < 0 or head_x >= width or 
            head_y < 0 or head_y >= height
        )
        
        # Check self collision (skip the head)
        self_collision = False
        for segment in snake_segments[1:]:
            if segment == snake_head:
                self_collision = True
                break
        
        # Check food collision
        food_collision = snake_head == food_position
        
        return {
            "boundary_collision": boundary_collision,
            "self_collision": self_collision,
            "food_collision": food_collision
        }

    @staticmethod
    def check_snake_food_collision(snake_head: Tuple[int, int], 
                                  food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if collision occurred, False otherwise
        """
        return snake_head == food_position

    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int], 
                                boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            True if collision occurred, False otherwise
        """
        width, height = boundaries
        head_x, head_y = snake_head
        
        return (
            head_x < 0 or head_x >= width or 
            head_y < 0 or head_y >= height
        )

    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of all snake segment positions
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Skip the head (first segment)
        head = snake_segments[0]
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False