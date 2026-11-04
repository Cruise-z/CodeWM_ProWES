"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game loop and components."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 20, grid_height: int = 15,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            segment_size: Size of each grid cell in pixels
        """
        # Store game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * segment_size,
                              self._grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self._food = Food(grid_width, grid_height, segment_size)
        self._collision = Collision(grid_width, grid_height, segment_size)
        
        # Initialize Pygame display
        pygame.display.set_mode((screen_width, screen_height))
        
        # Game state variables
        self._score = 0
        self._game_over = False
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution flow including event processing,
        updating game state, and rendering the display.
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for direction changes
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
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking collisions, and handling
        food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_segments = self._snake.segments
        food_position = self._food.position
        
        # Check if snake ate food
        if self._collision.check_collision(snake_segments, food_position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        
        # Check boundary collision
        if self._collision.check_boundary_collision(self._snake.head):
            self._game_over = True
        
        # Check self collision
        if self._collision.check_self_collision(snake_segments):
            self._game_over = True
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to render on
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw the food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1],
                       self._segment_size, self._segment_size)
        )
        
        # Update the display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as an integer
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game has ended, False otherwise
        """
        return self._game_over