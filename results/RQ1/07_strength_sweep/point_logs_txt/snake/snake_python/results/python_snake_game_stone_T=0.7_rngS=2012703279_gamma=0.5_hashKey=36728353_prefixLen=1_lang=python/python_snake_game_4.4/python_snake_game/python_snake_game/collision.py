"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection logic for the snake game."""

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 cell_size: int = 10) -> None:
        """
        Initialize collision detector with screen dimensions.

        Args:
            screen_size: Tuple of (width, height) representing the screen dimensions
            cell_size: Size of each grid cell in pixels
        """
        self._screen_width, self._screen_height = screen_size
        self._cell_size = cell_size

    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the screen boundaries.

        Args:
            head_position: Tuple of (x, y) coordinates of the snake's head

        Returns:
            True if collision with wall occurred, False otherwise
        """
        x, y = head_position
        
        # Check if head is outside screen boundaries
        return (x < 0 or x >= self._screen_width or 
                y < 0 or y >= self._screen_height)

    def check_self_collision(self, head_position: Tuple[int, int],
                           body_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.

        Args:
            head_position: Tuple of (x, y) coordinates of the snake's head
            body_positions: List of (x, y) coordinates of the snake's body segments

        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip checking the head itself (first element)
        for segment in body_positions[1:]:
            if segment == head_position:
                return True
        return False

    def check_food_collision(self, head_position: Tuple[int, int],
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.

        Args:
            head_position: Tuple of (x, y) coordinates of the snake's head
            food_position: Tuple of (x, y) coordinates of the food

        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position

    def check_collision(self, head_position: Tuple[int, int],
                       body_positions: List[Tuple[int, int]],
                       food_position: Tuple[int, int]) -> bool:
        """
        Check all possible collisions for the snake.

        Args:
            head_position: Tuple of (x, y) coordinates of the snake's head
            body_positions: List of (x, y) coordinates of the snake's body segments
            food_position: Tuple of (x, y) coordinates of the food

        Returns:
            True if any collision occurred, False otherwise
        """
        # Check wall collision
        if self.check_wall_collision(head_position):
            return True
            
        # Check self collision
        if self.check_self_collision(head_position, body_positions):
            return True
            
        # Check food collision (this doesn't count as a game over)
        # But we can use this to trigger food generation
        return False