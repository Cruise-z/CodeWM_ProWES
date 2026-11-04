"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """Handles collision detection logic for the snake game."""

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the collision detector with grid dimensions.

        Args:
            grid_size: Tuple of (width, height) representing the grid dimensions
        """
        self._grid_size = grid_size

    def check_collision(self, position: Tuple[int, int], 
                       other_positions: list) -> bool:
        """
        Check if the given position collides with any position in the list.

        Args:
            position: Tuple of (x, y) coordinates to check
            other_positions: List of (x, y) tuples to check against

        Returns:
            True if the position collides with any item in other_positions, False otherwise
        """
        return position in other_positions

    def check_boundaries(self, position: Tuple[int, int]) -> bool:
        """
        Check if the given position is within the game boundaries.

        Args:
            position: Tuple of (x, y) coordinates to check

        Returns:
            True if the position is within boundaries, False otherwise
        """
        x, y = position
        width, height = self._grid_size
        
        return 0 <= x < width and 0 <= y < height

    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the food.

        Args:
            snake_head: Tuple of (x, y) coordinates of the snake's head
            food_position: Tuple of (x, y) coordinates of the food

        Returns:
            True if the snake head collides with the food, False otherwise
        """
        return snake_head == food_position

    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_body: list) -> bool:
        """
        Check if the snake head collides with any part of its body.

        Args:
            snake_head: Tuple of (x, y) coordinates of the snake's head
            snake_body: List of (x, y) tuples representing snake segments

        Returns:
            True if the snake head collides with its body, False otherwise
        """
        # Exclude the head from the body check
        body_without_head = snake_body[1:]
        return self.check_collision(snake_head, body_without_head)