"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_snake_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the game with screen and grid parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_size: Dimensions of the game grid (width, height)
            initial_snake_position: Initial position of the snake's head
        """
        # Game window setup
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Game grid setup
        self._grid_size = grid_size
        
        # Create game entities
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the game.
        """
        # Initialize pygame
        pygame.init()
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
                    
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)
            
        # Cleanup
        pygame.quit()
        
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
            
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Get current positions
        snake_head = self._snake.get_head()
        snake_body = self._snake.get_body()
        food_position = self._food.get_position()
        
        # Check for collisions
        if self._collision.check_collision(snake_head, snake_body, food_position):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(snake_head, food_position):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 1
            
            # Generate new food
            self._food.generate_food(snake_body)
            
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * (self._screen_width // self._grid_size[0]),
                    segment[1] * (self._screen_height // self._grid_size[1]),
                    self._screen_width // self._grid_size[0],
                    self._screen_height // self._grid_size[1]
                )
            )
            
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                food_pos[0] * (self._screen_width // self._grid_size[0]),
                food_pos[1] * (self._screen_height // self._grid_size[1]),
                self._screen_width // self._grid_size[0],
                self._screen_height // self._grid_size[1]
            )
        )
        
        # Update display
        pygame.display.flip()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
        
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset(self._grid_size)
        self._collision.reset(self._grid_size)
        self._score = 0
        self._game_over = False