"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake consists of a list of body segments and has methods
    to move, grow, and retrieve its current position.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake head
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (10, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body by adding a new head position and
        removing the tail segment.
        """
        # Get the current head position
        head_x, head_y = self._body[0]
        
        # Calculate new head position based on direction
        new_head = (head_x + self._direction[0], head_y + self._direction[1])
        
        # Add new head to the beginning of the body
        self._body.insert(0, new_head)
        
        # Remove the tail segment (last element)
        self._body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position,
        effectively increasing the snake's length.
        """
        # Get the current tail position
        tail_x, tail_y = self._body[-1]
        
        # Add new tail segment at the same position as current tail
        self._body.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: The new direction as (x, y) tuple
        """
        self._direction = new_direction
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self._body[0]
        
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the complete body positions of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each body segment
        """
        return self._body.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any body segment,
            False otherwise
        """
        head = self._body[0]
        # Check if head position matches any body segment (excluding head itself)
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False