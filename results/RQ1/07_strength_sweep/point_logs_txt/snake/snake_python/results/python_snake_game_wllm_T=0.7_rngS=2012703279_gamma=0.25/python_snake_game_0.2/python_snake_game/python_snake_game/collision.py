"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-food, snake-wall, and snake-self collisions.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the Collision handler with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       snake_segments: list,
                       boundary_check: bool = True) -> dict:
        """
        Check all types of collisions for the current game state.
        
        Args:
            snake_head: Current position of the snake's head
            food_position: Current position of the food
            snake_segments: List of all snake segments
            boundary_check: Whether to check boundary collisions
            
        Returns:
            Dictionary containing collision status for different scenarios
        """
        # Check if snake ate the food
        food_collision = snake_head == food_position
        
        # Check if snake collided with itself
        self_collision = snake_head in snake_segments[1:]
        
        # Check if snake hit the boundary
        boundary_collision = False
        if boundary_check:
            head_x, head_y = snake_head
            grid_width, grid_height = self._grid_size
            boundary_collision = (head_x < 0 or head_x >= grid_width or 
                                head_y < 0 or head_y >= grid_height)
        
        return {
            "food": food_collision,
            "self": self_collision,
            "boundary": boundary_collision
        }
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundary.
        
        Args:
            snake_head: Current position of the snake's head
            
        Returns:
            True if collision with boundary occurred, False otherwise
        """
        head_x, head_y = snake_head
        grid_width, grid_height = self._grid_size
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: list) -> bool:
        """
        Check if the snake head has collided with its own body.
        
        Args:
            snake_head: Current position of the snake's head
            snake_segments: List of all snake segments
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        return snake_head in snake_segments[1:]
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: Current position of the snake's head
            food_position: Current position of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return snake_head == food_position