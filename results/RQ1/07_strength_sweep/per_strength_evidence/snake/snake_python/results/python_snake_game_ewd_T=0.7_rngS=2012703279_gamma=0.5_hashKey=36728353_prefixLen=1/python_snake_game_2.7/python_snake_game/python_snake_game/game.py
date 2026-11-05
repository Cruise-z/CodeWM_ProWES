"""
Game orchestration implementation for the Python Snake Game.

This module contains the Game class which manages the overall game lifecycle,
including initialization, main game loop, and event handling.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the overall game flow and manages game components.
    
    This class handles the main game loop, user input processing, 
    game state updates, and rendering.
    """
    
    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 segment_size: int = 20) -> None:
        """
        Initialize the game with screen dimensions and segment size.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            segment_size: The size of each snake and food segment in pixels
        """
        self._screen_size = screen_size
        self._segment_size = segment_size
        self._clock = pygame.time.Clock()
        self._running = True
        
        # Initialize game components
        self._initialize_game_components()
        
    def _initialize_game_components(self) -> None:
        """Initialize all game components including snake, food, and collision detector."""
        # Create snake at center of screen
        center_x = self._screen_size[0] // 2
        center_y = self._screen_size[1] // 2
        initial_position = (center_x // self._segment_size * self._segment_size,
                           center_y // self._segment_size * self._segment_size)
        
        self._snake = Snake(initial_position, self._segment_size)
        self._food = Food(self._screen_size, self._segment_size)
        self._collision = Collision(self._screen_size, self._segment_size)
        
        # Generate initial food position
        self._food.generate_food(self._snake.get_segments())
        
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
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
                    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Get current snake head position
        snake_head = self._snake.get_head()
        food_position = self._food.get_position()
        
        # Check for food collision
        if self._collision.check_collision(snake_head, food_position):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food(self._snake.get_segments())
            
        # Check for boundary collision
        if self._collision.check_boundary_collision(snake_head):
            self._running = False
            
        # Check for self collision
        if self._collision.check_self_collision(snake_head, self._snake.get_segments()):
            self._running = False
            
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game elements to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self._segment_size, self._segment_size))
            
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(screen, (255, 0, 0), 
                        pygame.Rect(food_pos[0], food_pos[1], 
                                  self._segment_size, self._segment_size))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and runs the game loop
        until the game is over.
        """
        # Initialize pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Main game loop
        while self._running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Render graphics
            self._render(screen)
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
    def get_score(self) -> int:
        """
        Get the current score based on snake length.
        
        Returns:
            Score calculated as snake length minus initial length (1)
        """
        return self._snake.get_length() - 1