"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game flow.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles the game loop and user input.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 30, initial_speed: int = 100):
        """
        Initialize the game with default parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
            initial_speed: Initial speed of the game in milliseconds.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state variables
        self._game_over = False
        self._score = 0
        self._speed = initial_speed
        
    @property
    def grid_width(self) -> int:
        """Get the width of the game grid."""
        return self._grid_width
        
    @property
    def grid_height(self) -> int:
        """Get the height of the game grid."""
        return self._grid_height
        
    @property
    def cell_size(self) -> int:
        """Get the size of each cell in pixels."""
        return self._cell_size
        
    @property
    def score(self) -> int:
        """Get the current score."""
        return self._score
        
    @property
    def game_over(self) -> bool:
        """Check if the game is over."""
        return self._game_over
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        screen_width = self._grid_width * self._cell_size
        screen_height = self._grid_height * self._cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_state()
            
            # Draw everything
            self._draw(screen)
            
            # Control game speed
            clock.tick(1000 // self._speed)
        
        # Clean up pygame resources
        pygame.quit()
        
        # Return appropriate status message
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        else:
            return "Game completed successfully"
    
    def _update_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food generation.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_collided, food_eaten = self._collision.check_collision(
            self._snake, self._food, self._grid_width, self._grid_height
        )
        
        # Handle collision results
        if snake_collided:
            self._game_over = True
        elif food_eaten:
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
            # Increase speed slightly with each food eaten
            self._speed = max(50, self._initial_speed - (self._score // 50) * 5)
    
    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            x, y = segment
            rect = pygame.Rect(x * self._cell_size, y * self._cell_size, 
                              self._cell_size, self._cell_size)
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green segments
        
        # Draw the food
        food_x, food_y = self._food.position
        food_rect = pygame.Rect(food_x * self._cell_size, food_y * self._cell_size,
                               self._cell_size, self._cell_size)
        pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
        
        # Update the display
        pygame.display.flip()