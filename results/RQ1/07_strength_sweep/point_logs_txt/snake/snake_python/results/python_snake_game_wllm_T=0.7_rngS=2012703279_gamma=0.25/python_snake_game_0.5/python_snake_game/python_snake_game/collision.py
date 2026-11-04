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
    that can occur during gameplay, such as snake-self collision,
    food collection, and boundary violations.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the Collision handler with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size

    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> dict:
        """
        Check all relevant collisions for the current game state.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segments (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            Dictionary containing collision status for different scenarios:
            - 'with_self': Boolean indicating self-collision
            - 'with_boundary': Boolean indicating boundary collision
            - 'with_food': Boolean indicating food collection
        """
        # Check collision with self
        with_self = self._check_self_collision(snake_head, snake_segments)
        
        # Check collision with boundaries
        with_boundary = self._check_boundary_collision(snake_head)
        
        # Check collision with food
        with_food = self._check_food_collision(snake_head, food_position)
        
        return {
            'with_self': with_self,
            'with_boundary': with_boundary,
            'with_food': with_food
        }

    def _check_self_collision(self, snake_head: Tuple[int, int], 
                             snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any of its body segments.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segments (x, y)
            
        Returns:
            True if head collides with body, False otherwise
        """
        # Skip checking if there's only one segment (head only)
        if len(snake_segments) < 2:
            return False
            
        # Check if head position matches any body segment (excluding head itself)
        for segment in snake_segments[1:]:
            if segment == snake_head:
                return True
        return False

    def _check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with game boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            
        Returns:
            True if head is outside grid boundaries, False otherwise
        """
        head_x, head_y = snake_head
        grid_width, grid_height = self._grid_size
        
        # Check if head is outside grid boundaries
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
        return False

    def _check_food_collision(self, snake_head: Tuple[int, int], 
                             food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if head collides with food, False otherwise
        """
        return snake_head == food_position