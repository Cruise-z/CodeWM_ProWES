"""
Game orchestration implementation for the Python Snake Game.

This module contains the Game class which manages the overall game lifecycle,
including initialization, main game loop, and event handling.
"""

from typing import Tuple, List
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the overall game lifecycle and manages game components.
    
    This class handles the main game loop, user input processing, 
    game state updates, and rendering of game elements.
    """
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and food item in pixels
            initial_snake_position: Initial position of the snake's head (x, y)
        """
        # Game window dimensions
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Create game window
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create game components
        self._snake = Snake(initial_snake_position, segment_size)
        self._food = Food(
            grid_width=screen_width // segment_size,
            grid_height=screen_height // segment_size,
            segment_size=segment_size
        )
        self._collision = Collision(screen_width, screen_height, segment_size)
        
        # Game state
        self._running = True
        self._clock = pygame.time.Clock()
        self._score = 0
        
        # Font for score display
        self._font = pygame.font.Font(None, 36)
    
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
        
        # Check for collisions
        snake_head = self._snake.head
        snake_segments = self._snake.segments
        food_position = self._food.position
        
        # Check for wall collision or self collision
        if self._collision.check_collision(
            snake_head, 
            snake_segments, 
            food_position,
            self._screen_width,
            self._screen_height
        ):
            self._running = False
        
        # Check for food collision
        if self._collision.check_food_collision(snake_head, food_position):
            # Grow the snake and generate new food
            self._snake.grow()
            self._score += 10
            self._food.generate_food(snake_segments)
    
    def _render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            segment_rect = self._snake.get_rect(segment)
            pygame.draw.rect(self._screen, (0, 255, 0), segment_rect)
        
        # Draw food
        food_rect = self._food.get_rect()
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering the display at a consistent frame rate.
        """
        while self._running:
            # Handle user input and events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Render everything to screen
            self._render()
            
            # Control game speed (FPS)
            self._clock.tick(10)  # 10 FPS for snake movement