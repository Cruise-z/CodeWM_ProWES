"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the snake game."""
    
    def __init__(self, 
                 grid_width: int = 20,
                 grid_height: int = 15,
                 cell_size: int = 30,
                 initial_snake_position: Tuple[int, int] = (10, 7),
                 initial_snake_direction: Tuple[int, int] = (1, 0),
                 initial_food_position: Optional[Tuple[int, int]] = None) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
            cell_size: Size of each cell in pixels
            initial_snake_position: Starting position of the snake
            initial_snake_direction: Initial direction of the snake
            initial_food_position: Optional initial position for food
        """
        # Game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Create game objects
        self._snake = Snake(initial_snake_position, initial_snake_direction)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Generate initial food
        self._food.generate_food(self._snake.body)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the result of the game ('quit' or 'game_over')
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen = pygame.display.set_mode(
            (self._grid_width * self._cell_size, 
             self._grid_height * self._cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move snake
            self._snake.move()
            
            # Check for food collision
            if self._collision.check_food_collision(self._snake, self._food):
                # Grow snake and generate new food
                self._snake.grow()
                self._food.generate_food(self._snake.body)
                self._score += 1
                
            # Check for collisions
            if self._collision.check_collision(self._snake, self._food):
                self._game_over = True
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.body:
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    (segment[0] * self._cell_size, 
                     segment[1] * self._cell_size, 
                     self._cell_size, 
                     self._cell_size)
                )
            
            # Draw food
            if self._food.generated:
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),  # Red color
                    (self._food.position[0] * self._cell_size, 
                     self._food.position[1] * self._cell_size, 
                     self._cell_size, 
                     self._cell_size)
                )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return appropriate status
        if not running:
            return "quit"
        else:
            return "game_over"
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score of the game
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over