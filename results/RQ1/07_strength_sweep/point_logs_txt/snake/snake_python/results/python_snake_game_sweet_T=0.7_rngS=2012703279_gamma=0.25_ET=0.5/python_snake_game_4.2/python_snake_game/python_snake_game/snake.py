"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y).
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growing: bool = False

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of tuples representing the coordinates of each segment.
        """
        return self._segments.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple representing the x, y coordinates of the head.
        """
        return self._segments[0]

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the snake's segments by adding a new head
        at the current position plus the direction vector and removing
        the tail unless the snake is growing.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail if not growing
        if not self._growing:
            self._segments.pop()
        else:
            # Reset growing flag after growing
            self._growing = False

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        This method marks the snake to grow on the next move.
        """
        self._growing = True

    def get_body_segments(self) -> List[Tuple[int, int]]:
        """
        Get all body segments except the head.
        
        Returns:
            List of tuples representing the coordinates of body segments.
        """
        return self._segments[1:].copy()