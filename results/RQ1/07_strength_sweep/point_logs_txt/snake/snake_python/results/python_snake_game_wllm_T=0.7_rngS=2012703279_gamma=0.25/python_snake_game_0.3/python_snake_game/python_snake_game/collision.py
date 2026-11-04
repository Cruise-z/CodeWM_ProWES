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
        Initialize the Collision handler with grid dimensions.
        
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
            snake_head: Current position of the snake's head
            snake_segments: List of all snake segments
            food_position: Current position of the food
            
        Returns:
            Dictionary containing collision results with boolean values
        """
        # Check if snake collides with itself
        self_collision = self._check_self_collision(snake_head, snake_segments)
        
        # Check if snake collides with boundaries
        boundary_collision = self._check_boundary_collision(snake_head)
        
        # Check if snake eats food
        food_collision = self._check_food_collision(snake_head, food_position)
        
        return {
            "self_collision": self_collision,
            "boundary_collision": boundary_collision,
            "food_collision": food_collision
        }
    
    def _check_self_collision(self, snake_head: Tuple[int, int], 
                             snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any of its body segments.
        
        Args:
            snake_head: Position of the snake's head
            snake_segments: List of all snake segments
            
        Returns:
            True if collision detected, False otherwise
        """
        # Skip checking if there's only one segment (head)
        if len(snake_segments) < 2:
            return False
            
        # Check if head position matches any body segment (excluding head itself)
        for segment in snake_segments[1:]:
            if segment == snake_head:
                return True
        return False
    
    def _check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head exceeds game boundaries.
        
        Args:
            snake_head: Position of the snake's head
            
        Returns:
            True if collision detected, False otherwise
        """
        head_x, head_y = snake_head
        grid_width, grid_height = self._grid_size
        
        # Check if head is outside the grid boundaries
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
        return False
    
    def _check_food_collision(self, snake_head: Tuple[int, int], 
                             food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: Position of the snake's head
            food_position: Position of the food
            
        Returns:
            True if collision detected, False otherwise
        """
        return snake_head == food_position