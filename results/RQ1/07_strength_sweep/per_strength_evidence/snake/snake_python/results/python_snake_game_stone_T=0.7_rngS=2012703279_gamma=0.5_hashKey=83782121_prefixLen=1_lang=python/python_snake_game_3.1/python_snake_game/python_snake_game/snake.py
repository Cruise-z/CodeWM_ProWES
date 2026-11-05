"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of a list of segments, each with x and y coordinates.
    It can move in four directions (up, down, left, right) and grows when it eats food.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: str = "RIGHT"
        self._growth_pending: int = 0

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing the snake's body segments
        """
        return self._segments.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) position of the snake's head
        """
        return self._segments[0]

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the snake's segments by:
        1. Removing the tail segment
        2. Adding a new head segment based on current direction
        """
        if not self._segments:
            return
            
        # Get the current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position based on direction
        if self._direction == "UP":
            new_head = (head_x, head_y - 10)
        elif self._direction == "DOWN":
            new_head = (head_x, head_y + 10)
        elif self._direction == "LEFT":
            new_head = (head_x - 10, head_y)
        elif self._direction == "RIGHT":
            new_head = (head_x + 10, head_y)
        else:
            # Default to current head position if invalid direction
            new_head = (head_x, head_y)
            
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._segments.pop()

    def change_direction(self, direction: str) -> None:
        """
        Change the snake's moving direction.
        
        Args:
            direction: The new direction ("UP", "DOWN", "LEFT", or "RIGHT")
        """
        # Prevent 180-degree turns
        if (
            (direction == "UP" and self._direction != "DOWN") or
            (direction == "DOWN" and self._direction != "UP") or
            (direction == "LEFT" and self._direction != "RIGHT") or
            (direction == "RIGHT" and self._direction != "LEFT")
        ):
            self._direction = direction

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment.
        
        The growth occurs when the snake eats food. The next call to move()
        will not remove the tail segment, effectively growing the snake.
        """
        self._growth_pending += 1

    def get_body_segments(self) -> List[Tuple[int, int]]:
        """
        Get all body segments except the head.
        
        Returns:
            List of (x, y) tuples representing the snake's body segments
        """
        return self._segments[1:].copy()

    def is_colliding_with_self(self) -> bool:
        """
        Check if the snake's head collides with any of its body segments.
        
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        if len(self._segments) < 2:
            return False
            
        head = self._segments[0]
        # Check if head position matches any body segment
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False