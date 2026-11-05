"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position management.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or boundaries.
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
            List of (x, y) coordinates representing each segment
        """
        return self._segments.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y)
        """
        return self._segments[0]

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the positions of all segments based on the current direction.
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
            # Default case - no movement
            new_head = (head_x, head_y)
        
        # Add new head position
        new_segments = [new_head] + self._segments
        
        # Remove tail segment if no growth is pending
        if self._growth_pending <= 0:
            new_segments.pop()
        else:
            # Decrease growth counter
            self._growth_pending -= 1
            
        # Update segments
        self._segments = new_segments

    def change_direction(self, direction: str) -> None:
        """
        Change the direction of the snake.
        
        Prevents 180-degree turns (e.g., from UP to DOWN).
        
        Args:
            direction: The new direction ("UP", "DOWN", "LEFT", "RIGHT")
        """
        # Prevent 180-degree turns
        if (
            (self._direction == "UP" and direction != "DOWN") or
            (self._direction == "DOWN" and direction != "UP") or
            (self._direction == "LEFT" and direction != "RIGHT") or
            (self._direction == "RIGHT" and direction != "LEFT")
        ):
            self._direction = direction

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment.
        
        The growth occurs after the next move operation.
        """
        self._growth_pending += 1

    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
        """
        self._segments = [initial_position]
        self._direction = "RIGHT"
        self._growth_pending = 0