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
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, updates game objects, and handles
    the main game loop including rendering and user input processing.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
        """
        # Game window dimensions
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Game grid dimensions
        self._grid_width = grid_width
        self._grid_height = grid_height
        
        # Segment size (assumes square segments)
        self._segment_size = 20
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * self._segment_size,
                             self._grid_height // 2 * self._segment_size),
            segment_size=self._segment_size
        )
        
        self._food = Food(
            grid_size=(self._grid_width, self._grid_height),
            segment_size=self._segment_size
        )
        
        # Game state
        self._running = False
        self._score = 0
        
        # Pygame setup
        self._screen = None
        self._clock = None

    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Initializes Pygame, creates the game window, and runs the game loop
        until the game is exited.
        
        Returns:
            None if successful, error message string if failed
        """
        try:
            # Initialize Pygame
            pygame.init()
            
            # Setup display
            self._screen = pygame.display.set_mode(
                (self._screen_width, self._screen_height)
            )
            pygame.display.set_caption("Python Snake Game")
            
            # Setup clock for frame rate control
            self._clock = pygame.time.Clock()
            
            # Set running flag
            self._running = True
            
            # Main game loop
            while self._running:
                # Handle events
                self._handle_events()
                
                # Update game state
                self._update()
                
                # Render everything
                self._render()
                
                # Control game speed
                self._clock.tick(10)  # 10 FPS
                
        except Exception as e:
            return f"Error running game: {str(e)}"
        finally:
            # Cleanup Pygame
            pygame.quit()
            
        return None

    def _handle_events(self) -> None:
        """
        Handle Pygame events including user input and window events.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for snake direction
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        boundaries = (self._screen_width, self._screen_height)
        
        # Check boundary collision
        if Collision.check_snake_boundary_collision(self._snake, boundaries):
            self._running = False
            
        # Check self collision
        if Collision.check_snake_self_collision(self._snake):
            self._running = False
            
        # Check food collision
        if Collision.check_snake_food_collision(self._snake, self._food):
            # Grow snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.segments)

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Update display
        pygame.display.flip()