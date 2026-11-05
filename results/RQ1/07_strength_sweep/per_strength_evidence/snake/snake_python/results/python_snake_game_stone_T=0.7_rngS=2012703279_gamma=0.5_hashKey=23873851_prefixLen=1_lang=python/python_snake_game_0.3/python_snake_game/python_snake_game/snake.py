"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from collections import deque


class Snake:
    """Represents the snake in the game with its position and movement logic."""
    
    def __init__(self, initial_position: List[Tuple[int, int]]):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's body segments.
        """
        self._body = deque(initial_position)
        self._direction = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves forward and the tail segment is removed.
        """
        # Get the current head position
        head_x, head_y = self._body[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self._direction[0]
        new_head_y = head_y + self._direction[1]
        
        # Add new head position to the front
        self._body.appendleft((new_head_x, new_head_y))
        
        # Remove the last segment (tail)
        self._body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food.
        """
        # Get the current tail position
        tail_x, tail_y = self._body[-1]
        
        # Add new segment at the tail position
        self._body.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
        """
        self._direction = new_direction
        
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all body segments.
        
        Returns:
            List of (x, y) tuples representing the snake's body segments.
        """
        return list(self._body)
        
    def get_head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._body[0]
        
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            Integer representing the number of body segments.
        """
        return len(self._body)