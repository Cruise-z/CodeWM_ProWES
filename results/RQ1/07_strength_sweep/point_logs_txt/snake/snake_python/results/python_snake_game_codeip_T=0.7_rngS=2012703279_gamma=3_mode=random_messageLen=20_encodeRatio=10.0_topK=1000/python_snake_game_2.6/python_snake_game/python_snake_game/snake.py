"""
Snake entity module for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from python_snake_game.collision import Collision


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of a list of body segments, where each segment
    is represented as a (x, y) coordinate tuple. The head of the snake
    is at index 0.
    """

    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake head as (x, y).
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growth_pending: int = 0

    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body segments of the snake.
        
        Returns:
            List of (x, y) tuples representing the snake body segments.
        """
        return self._body.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            The (x, y) coordinates of the snake head.
        """
        return self._body[0]

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the snake's body by adding a new head position
        and removing the tail unless growth is pending.
        """
        if not self._body:
            return
            
        # Calculate new head position based on current direction
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._body.pop()

    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will add a new segment in the next move operation.
        This allows the snake to grow gradually rather than instantly.
        """
        self._growth_pending += 1

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction.
                           Valid values are (-1, 0), (1, 0), (0, -1), (0, 1).
        
        Note:
            The snake cannot reverse direction (i.e., change to opposite direction).
        """
        # Prevent reversing direction
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        if len(self._body) < 2:
            return False
            
        head = self._body[0]
        # Check if head collides with any body segment except the head itself
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False

    def reset(self, initial_position: Tuple[int, int] = (10, 10)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake head as (x, y).
        """
        self._body = [initial_position]
        self._direction = (1, 0)
        self._growth_pending = 0