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
        
        The head moves forward, and the tail is removed unless the snake grows.
        """
        # Get the current head position
        head_x, head_y = self._body[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self._direction[0]
        new_head_y = head_y + self._direction[1]
        
        # Add new head position to the front
        self._body.appendleft((new_head_x, new_head_y))
        
        # Remove the tail (unless snake grows)
        self._body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will retain its current length plus one additional segment.
        """
        # Get the current tail position
        tail_x, tail_y = self._body[-1]
        
        # Add new tail segment in the same position as the current tail
        self._body.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._body[0]
        
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all body segments.
        
        Returns:
            List of (x, y) tuples representing each body segment.
        """
        return list(self._body)
        
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            Integer representing the number of body segments.
        """
        return len(self._body)
        
    def collides_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any body segment, False otherwise.
        """
        head = self._body[0]
        # Check if head position matches any body segment (excluding head itself)
        for segment in list(self._body)[1:]:
            if segment == head:
                return True
        return False