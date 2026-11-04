"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from python_snake_game.food import Food


class Snake:
    """Represents the snake in the game with its position and movement logic."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (10, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body positions by adding a new head position
        and removing the tail position.
        """
        # Get the current head position
        head_x, head_y = self._body[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self._direction[0]
        new_head_y = head_y + self._direction[1]
        
        # Add new head position to the beginning of the body
        self._body.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (tail) to maintain length
        self._body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail position.
        
        This method is typically called when the snake eats food.
        """
        # Get the current tail position
        tail_x, tail_y = self._body[-1]
        
        # Add a new segment at the tail position
        self._body.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        self._direction = new_direction
        
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.
        
        Returns:
            List of tuples representing the snake's body segments
        """
        return self._body[:]
        
    def get_head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple representing the snake's head position (x, y)
        """
        return self._body[0]
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        # Get the head position
        head = self.get_head()
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in self._body[1:]:
            if segment == head:
                return True
                
        return False