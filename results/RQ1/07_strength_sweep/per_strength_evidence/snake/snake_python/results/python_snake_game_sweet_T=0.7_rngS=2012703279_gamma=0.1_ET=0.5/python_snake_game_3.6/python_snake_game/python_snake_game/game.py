"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with default grid size.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.snake = Snake()
        self.food = Food(grid_width, grid_height)
        self.collision = Collision(grid_width, grid_height)
        self.game_over = False
        self.score = 0
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # For this implementation, we'll simulate a simple game loop
        # In a real pygame implementation, this would be more complex
        try:
            # Move snake
            self.snake.move()
            
            # Check for collisions
            collision_type = self.collision.check_collision(self.snake, self.food)
            
            # Handle collisions
            if collision_type == "wall" or collision_type == "self":
                self.game_over = True
                return "Game Over"
            elif collision_type == "food":
                # Grow snake and generate new food
                self.snake.grow()
                self.food.generate_food()
                self.score += 1
                
            return None
            
        except Exception as e:
            return f"Error during game execution: {str(e)}"
            
    def get_game_state(self) -> dict:
        """
        Get the current state of the game.
        
        Returns:
            Dictionary containing game state information.
        """
        return {
            "snake_body": self.snake.get_body_positions(),
            "food_position": self.food.get_position(),
            "score": self.score,
            "game_over": self.game_over
        }
        
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
        """
        self.snake.change_direction(direction)