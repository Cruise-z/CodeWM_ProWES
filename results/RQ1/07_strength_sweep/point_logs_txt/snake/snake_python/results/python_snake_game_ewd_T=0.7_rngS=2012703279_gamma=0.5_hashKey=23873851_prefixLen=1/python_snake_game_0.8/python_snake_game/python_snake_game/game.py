"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with specified dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            screen_width: Width of the game window.
            screen_height: Height of the game window.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key presses for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        return "success"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle collision results
        if collision_type == "wall" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        snake_color = (0, 255, 0)  # Green
        segment_size = (
            self._screen_width // self._grid_width,
            self._screen_height // self._grid_height
        )
        
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * segment_size[0],
                segment[1] * segment_size[1],
                segment_size[0],
                segment_size[1]
            )
            pygame.draw.rect(screen, snake_color, rect)
        
        # Draw the food
        food_color = (255, 0, 0)  # Red
        food_rect = pygame.Rect(
            self._food.position[0] * segment_size[0],
            self._food.position[1] * segment_size[1],
            segment_size[0],
            segment_size[1]
        )
        pygame.draw.rect(screen, food_color, food_rect)
        
        # Update the display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over